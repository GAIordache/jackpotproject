package com.sporty.jackpot.controller;

import com.sporty.jackpot.model.JackpotContributionConfig;
import com.sporty.jackpot.model.JackpotRewardConfig;
import com.sporty.jackpot.repository.JackpotRepository;
import com.sporty.jackpot.service.JackpotContributionConfigService;
import com.sporty.jackpot.service.JackpotQueryService;
import com.sporty.jackpot.service.JackpotRewardConfigService;
import com.sporty.jackpot.service.JackpotService;
import com.sporty.jackpot.service.criteria.JackpotCriteria;
import com.sporty.jackpot.service.dto.JackpotDTO;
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
 * REST controller for managing {@link com.sporty.jackpot.model.Jackpot}.
 */
@RestController
@RequestMapping("/api/jackpots")
public class JackpotResource {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotResource.class);

    private static final String ENTITY_NAME = "jackpot";

    @Value("${spring.application.name}")
    private String applicationName;

    private final JackpotService jackpotService;

    private final JackpotRepository jackpotRepository;

    private final JackpotQueryService jackpotQueryService;

    private final JackpotContributionConfigService jackpotContributionConfigService;

    private final JackpotRewardConfigService jackpotRewardConfigService;

    public JackpotResource(JackpotService jackpotService, JackpotRepository jackpotRepository,
                           JackpotQueryService jackpotQueryService, JackpotContributionConfigService jackpotContributionConfigService,
                           JackpotRewardConfigService jackpotRewardConfigService) {
        this.jackpotService = jackpotService;
        this.jackpotRepository = jackpotRepository;
        this.jackpotQueryService = jackpotQueryService;
        this.jackpotContributionConfigService = jackpotContributionConfigService;
        this.jackpotRewardConfigService = jackpotRewardConfigService;
    }

    /**
     * {@code POST  /jackpots} : Create a new jackpot.
     *
     * @param jackpotDTO the jackpotDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jackpotDTO, or with status {@code 400 (Bad Request)} if the jackpot has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JackpotDTO> createJackpot(@RequestBody JackpotDTO jackpotDTO) throws URISyntaxException {
        LOG.debug("REST request to save Jackpot : {}", jackpotDTO);
        if (jackpotDTO.getId() != null) {
            throw new BadRequestAlertException("A new jackpot cannot already have an ID", ENTITY_NAME, "idexists");
        }
        if (jackpotDTO.getJackpotContributionConfig() != null && jackpotDTO.getJackpotContributionConfig().getId() != null) {
            if(!jackpotContributionConfigService.findOne(jackpotDTO.getJackpotContributionConfig().getId()).isPresent()) {
                throw new BadRequestAlertException("jackpotContributionConfig ID is not valid", ENTITY_NAME, "jackpotContributionConfigidmissing");
            }
        } else {
            throw new BadRequestAlertException("A new Jackpot needs to have a jackpotContributionConfig ID", ENTITY_NAME, "jackpotContributionConfigidmissing");
        }
        if (jackpotDTO.getJackpotRewardConfig() != null && jackpotDTO.getJackpotRewardConfig().getId() != null) {
            if(!jackpotRewardConfigService.findOne(jackpotDTO.getJackpotRewardConfig().getId()).isPresent()) {
                throw new BadRequestAlertException("getJackpotRewardConfig ID is not valid", ENTITY_NAME, "jackpotidmissing");
            }
        } else {
            throw new BadRequestAlertException("A new Jackpot needs to have a getJackpotRewardConfig ID", ENTITY_NAME, "jackpotidmissing");
        }
        // TODO same checks for update Jackpots
        jackpotDTO = jackpotService.save(jackpotDTO);
        return ResponseEntity.created(new URI("/api/jackpots/" + jackpotDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jackpotDTO.getId().toString()))
            .body(jackpotDTO);
    }

    /**
     * {@code PUT  /jackpots/:id} : Updates an existing jackpot.
     *
     * @param id the id of the jackpotDTO to save.
     * @param jackpotDTO the jackpotDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jackpotDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JackpotDTO> updateJackpot(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotDTO jackpotDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Jackpot : {}, {}", id, jackpotDTO);
        if (jackpotDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jackpotDTO = jackpotService.update(jackpotDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotDTO.getId().toString()))
            .body(jackpotDTO);
    }

    /**
     * {@code PATCH  /jackpots/:id} : Partial updates given fields of an existing jackpot, field will ignore if it is null
     *
     * @param id the id of the jackpotDTO to save.
     * @param jackpotDTO the jackpotDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jackpotDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jackpotDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JackpotDTO> partialUpdateJackpot(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotDTO jackpotDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update Jackpot partially : {}, {}", id, jackpotDTO);
        if (jackpotDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JackpotDTO> result = jackpotService.partialUpdate(jackpotDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jackpots} : get all the jackpots.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of jackpots in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JackpotDTO>> getAllJackpots(
        JackpotCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get Jackpots by criteria: {}", criteria);

        Page<JackpotDTO> page = jackpotQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jackpots/count} : count all the jackpots.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJackpots(JackpotCriteria criteria) {
        LOG.debug("REST request to count Jackpots by criteria: {}", criteria);
        return ResponseEntity.ok().body(jackpotQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jackpots/:id} : get the "id" jackpot.
     *
     * @param id the id of the jackpotDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jackpotDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JackpotDTO> getJackpot(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Jackpot : {}", id);
        Optional<JackpotDTO> jackpotDTO = jackpotService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jackpotDTO);
    }

    /**
     * {@code DELETE  /jackpots/:id} : delete the "id" jackpot.
     *
     * @param id the id of the jackpotDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJackpot(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Jackpot : {}", id);
        jackpotService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
