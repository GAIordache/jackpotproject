package com.sporty.jackpot.controller;

import com.sporty.jackpot.repository.JackpotRewardRepository;
import com.sporty.jackpot.service.JackpotRewardQueryService;
import com.sporty.jackpot.service.JackpotRewardService;
import com.sporty.jackpot.service.criteria.JackpotRewardCriteria;
import com.sporty.jackpot.service.dto.JackpotRewardDTO;
import com.sporty.jackpot.controller.errors.BadRequestAlertException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * REST controller for managing {@link com.sporty.jackpot.model.JackpotReward}.
 */
@RestController
@RequestMapping("/api/jackpot-rewards")
public class JackpotRewardResource {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotRewardResource.class);

    private static final String ENTITY_NAME = "jackpotReward";

    @Value("${spring.application.name}")
    private String applicationName;

    private final JackpotRewardService jackpotRewardService;

    private final JackpotRewardRepository jackpotRewardRepository;

    private final JackpotRewardQueryService jackpotRewardQueryService;

    public JackpotRewardResource(
        JackpotRewardService jackpotRewardService,
        JackpotRewardRepository jackpotRewardRepository,
        JackpotRewardQueryService jackpotRewardQueryService
    ) {
        this.jackpotRewardService = jackpotRewardService;
        this.jackpotRewardRepository = jackpotRewardRepository;
        this.jackpotRewardQueryService = jackpotRewardQueryService;
    }

    /**
     * {@code POST  /jackpot-rewards} : Create a new jackpotReward.
     *
     * @param jackpotRewardDTO the jackpotRewardDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jackpotRewardDTO, or with status {@code 400 (Bad Request)} if the jackpotReward has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JackpotRewardDTO> createJackpotReward(@RequestBody JackpotRewardDTO jackpotRewardDTO) throws URISyntaxException {
        LOG.debug("REST request to save JackpotReward : {}", jackpotRewardDTO);
        if (jackpotRewardDTO.getId() != null) {
            throw new BadRequestAlertException("A new jackpotReward cannot already have an ID", ENTITY_NAME, "idexists");
        }
        jackpotRewardDTO = jackpotRewardService.save(jackpotRewardDTO);
        return ResponseEntity.created(new URI("/api/jackpot-rewards/" + jackpotRewardDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jackpotRewardDTO.getId().toString()))
            .body(jackpotRewardDTO);
    }

    /**
     * {@code PUT  /jackpot-rewards/:id} : Updates an existing jackpotReward.
     *
     * @param id the id of the jackpotRewardDTO to save.
     * @param jackpotRewardDTO the jackpotRewardDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotRewardDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotRewardDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jackpotRewardDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JackpotRewardDTO> updateJackpotReward(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotRewardDTO jackpotRewardDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update JackpotReward : {}, {}", id, jackpotRewardDTO);
        if (jackpotRewardDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotRewardDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotRewardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jackpotRewardDTO = jackpotRewardService.update(jackpotRewardDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotRewardDTO.getId().toString()))
            .body(jackpotRewardDTO);
    }

    /**
     * {@code PATCH  /jackpot-rewards/:id} : Partial updates given fields of an existing jackpotReward, field will ignore if it is null
     *
     * @param id the id of the jackpotRewardDTO to save.
     * @param jackpotRewardDTO the jackpotRewardDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotRewardDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotRewardDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jackpotRewardDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jackpotRewardDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JackpotRewardDTO> partialUpdateJackpotReward(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotRewardDTO jackpotRewardDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update JackpotReward partially : {}, {}", id, jackpotRewardDTO);
        if (jackpotRewardDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotRewardDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotRewardRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JackpotRewardDTO> result = jackpotRewardService.partialUpdate(jackpotRewardDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotRewardDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jackpot-rewards} : get all the jackpotRewards.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of jackpotRewards in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JackpotRewardDTO>> getAllJackpotRewards(
        JackpotRewardCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get JackpotRewards by criteria: {}", criteria);

        Page<JackpotRewardDTO> page = jackpotRewardQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jackpot-rewards/count} : count all the jackpotRewards.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJackpotRewards(JackpotRewardCriteria criteria) {
        LOG.debug("REST request to count JackpotRewards by criteria: {}", criteria);
        return ResponseEntity.ok().body(jackpotRewardQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jackpot-rewards/:id} : get the "id" jackpotReward.
     *
     * @param id the id of the jackpotRewardDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jackpotRewardDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JackpotRewardDTO> getJackpotReward(@PathVariable("id") Long id) {
        LOG.debug("REST request to get JackpotReward : {}", id);
        Optional<JackpotRewardDTO> jackpotRewardDTO = jackpotRewardService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jackpotRewardDTO);
    }

    /**
     * {@code DELETE  /jackpot-rewards/:id} : delete the "id" jackpotReward.
     *
     * @param id the id of the jackpotRewardDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJackpotReward(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete JackpotReward : {}", id);
        jackpotRewardService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
