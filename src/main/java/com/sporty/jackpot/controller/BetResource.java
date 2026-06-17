package com.sporty.jackpot.controller;

import com.sporty.jackpot.controller.errors.BadRequestAlertException;
import com.sporty.jackpot.controller.responseutils.HeaderUtil;
import com.sporty.jackpot.controller.responseutils.PaginationUtil;
import com.sporty.jackpot.controller.responseutils.ResponseUtil;
import com.sporty.jackpot.kafka.BetKafkaMessage;
import com.sporty.jackpot.kafka.BetKafkaProducer;
import com.sporty.jackpot.repository.BetRepository;
import com.sporty.jackpot.service.BetQueryService;
import com.sporty.jackpot.service.BetService;
import com.sporty.jackpot.service.JackpotService;
import com.sporty.jackpot.service.criteria.BetCriteria;
import com.sporty.jackpot.service.dto.BetDTO;
import com.sporty.jackpot.service.dto.JackpotRewardDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * REST controller for managing {@link com.sporty.jackpot.model.Bet}.
 */
@RestController
@RequestMapping("/api/bets")
public class BetResource {

    private static final Logger LOG = LoggerFactory.getLogger(BetResource.class);

    private static final String ENTITY_NAME = "bet";

    @Value("${spring.application.name}")
    private String applicationName;

    private final BetService betService;

    private final BetRepository betRepository;

    private final BetQueryService betQueryService;

    private final BetKafkaProducer betKafkaProducer;

    private final JackpotService jackpotService;

    public BetResource(BetService betService, BetRepository betRepository, BetQueryService betQueryService,
                       BetKafkaProducer betKafkaProducer, JackpotService jackpotService) {
        this.betService = betService;
        this.betRepository = betRepository;
        this.betQueryService = betQueryService;
        this.betKafkaProducer = betKafkaProducer;
        this.jackpotService = jackpotService;
    }

    /**
     * {@code POST  /bets} : Create a new bet.
     *
     * @param betDTO the betDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new betDTO, or with status {@code 400 (Bad Request)} if the bet has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<BetDTO> createBet(@RequestBody BetDTO betDTO) throws URISyntaxException {
        LOG.debug("REST request to save Bet : {}", betDTO);
        if (betDTO.getId() != null) {
            throw new BadRequestAlertException("A new bet cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (betDTO.getJackpot() != null && betDTO.getJackpot().getId() != null) {
            if(!jackpotService.findOne(betDTO.getJackpot().getId()).isPresent()) {
                throw new BadRequestAlertException("Jackpot ID is not valid", ENTITY_NAME, "jackpotidmissing");
            }
        } else {
            throw new BadRequestAlertException("A new bet needs to have a jackpot ID", ENTITY_NAME, "jackpotidmissing");
        }
        //TODO same check for update bets
        betDTO = betService.save(betDTO);

        BetKafkaMessage message =
                new BetKafkaMessage(
                        betDTO.getId(),
                        betDTO.getUser(),
                        betDTO.getJackpot().getId(),
                        betDTO.getBetAmount()
                );
        betKafkaProducer.publishBet(message);


        return ResponseEntity.created(new URI("/api/bets/" + betDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, betDTO.getId().toString()))
            .body(betDTO);
    }

    /**
     * {@code PUT  /bets/:id} : Updates an existing bet.
     *
     * @param id the id of the betDTO to save.
     * @param betDTO the betDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated betDTO,
     * or with status {@code 400 (Bad Request)} if the betDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the betDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<BetDTO> updateBet(@PathVariable(value = "id", required = false) final Long id, @RequestBody BetDTO betDTO)
        throws URISyntaxException {
        LOG.debug("REST request to update Bet : {}, {}", id, betDTO);
        if (betDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, betDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!betRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        betDTO = betService.update(betDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, betDTO.getId().toString()))
            .body(betDTO);
    }

    /**
     * {@code PATCH  /bets/:id} : Partial updates given fields of an existing bet, field will ignore if it is null
     *
     * @param id the id of the betDTO to save.
     * @param betDTO the betDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated betDTO,
     * or with status {@code 400 (Bad Request)} if the betDTO is not valid,
     * or with status {@code 404 (Not Found)} if the betDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the betDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<BetDTO> partialUpdateBet(@PathVariable(value = "id", required = false) final Long id, @RequestBody BetDTO betDTO)
        throws URISyntaxException {
        LOG.debug("REST request to partial update Bet partially : {}, {}", id, betDTO);
        if (betDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, betDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!betRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<BetDTO> result = betService.partialUpdate(betDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, betDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /bets} : get all the bets.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of bets in body.
     */
    @GetMapping("")
    public ResponseEntity<List<BetDTO>> getAllBets(
        BetCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Bets by criteria: {}", criteria);

        Page<BetDTO> page = betQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /bets/count} : count all the bets.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countBets(BetCriteria criteria) {
        LOG.debug("REST request to count Bets by criteria: {}", criteria);
        return ResponseEntity.ok().body(betQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /bets/:id} : get the "id" bet.
     *
     * @param id the id of the betDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the betDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<BetDTO> getBet(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Bet : {}", id);
        Optional<BetDTO> betDTO = betService.findOne(id);
        return ResponseUtil.wrapOrNotFound(betDTO);
    }

    /**
     * {@code DELETE  /bets/:id} : delete the "id" bet.
     *
     * @param id the id of the betDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBet(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Bet : {}", id);
        betService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }

    /**
     * {@code POST  /{betId}/evaluate-jackpot} : evaluate if the bet is a winning one.
     * @param betId
     * @return JackpotRewardDTO
     */
    @PostMapping("/{betId}/evaluate-bet")
    public ResponseEntity<JackpotRewardDTO> evaluateJackpot(
            @PathVariable Long betId) {

        Optional<BetDTO> bet = betService.findOne(betId);

        if (bet.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        JackpotRewardDTO response =
                betService.evaluateBetForReward(betId);

        return ResponseEntity.ok(response);
    }
}
