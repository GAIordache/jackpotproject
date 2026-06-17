package com.sporty.jackpot.controller;

import com.sporty.jackpot.repository.JackpotContributionRepository;
import com.sporty.jackpot.service.JackpotContributionQueryService;
import com.sporty.jackpot.service.JackpotContributionService;
import com.sporty.jackpot.service.criteria.JackpotContributionCriteria;
import com.sporty.jackpot.service.dto.JackpotContributionDTO;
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
 * REST controller for managing {@link com.sporty.jackpot.model.JackpotContribution}.
 */
@RestController
@RequestMapping("/api/jackpot-contributions")
public class JackpotContributionResource {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotContributionResource.class);

    private static final String ENTITY_NAME = "jackpotContribution";

    @Value("${spring.application.name}")
    private String applicationName;

    private final JackpotContributionService jackpotContributionService;

    private final JackpotContributionRepository jackpotContributionRepository;

    private final JackpotContributionQueryService jackpotContributionQueryService;

    public JackpotContributionResource(
        JackpotContributionService jackpotContributionService,
        JackpotContributionRepository jackpotContributionRepository,
        JackpotContributionQueryService jackpotContributionQueryService
    ) {
        this.jackpotContributionService = jackpotContributionService;
        this.jackpotContributionRepository = jackpotContributionRepository;
        this.jackpotContributionQueryService = jackpotContributionQueryService;
    }

    /**
     * {@code POST  /jackpot-contributions} : Create a new jackpotContribution.
     *
     * @param jackpotContributionDTO the jackpotContributionDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jackpotContributionDTO, or with status {@code 400 (Bad Request)} if the jackpotContribution has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JackpotContributionDTO> createJackpotContribution(@RequestBody JackpotContributionDTO jackpotContributionDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save JackpotContribution : {}", jackpotContributionDTO);
        if (jackpotContributionDTO.getId() != null) {
            throw new BadRequestAlertException("A new jackpotContribution cannot already have an ID", ENTITY_NAME, "idexists");
        }
        jackpotContributionDTO = jackpotContributionService.save(jackpotContributionDTO);
        return ResponseEntity.created(new URI("/api/jackpot-contributions/" + jackpotContributionDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jackpotContributionDTO.getId().toString()))
            .body(jackpotContributionDTO);
    }

    /**
     * {@code PUT  /jackpot-contributions/:id} : Updates an existing jackpotContribution.
     *
     * @param id the id of the jackpotContributionDTO to save.
     * @param jackpotContributionDTO the jackpotContributionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotContributionDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotContributionDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jackpotContributionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JackpotContributionDTO> updateJackpotContribution(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotContributionDTO jackpotContributionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update JackpotContribution : {}, {}", id, jackpotContributionDTO);
        if (jackpotContributionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotContributionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotContributionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jackpotContributionDTO = jackpotContributionService.update(jackpotContributionDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotContributionDTO.getId().toString()))
            .body(jackpotContributionDTO);
    }

    /**
     * {@code PATCH  /jackpot-contributions/:id} : Partial updates given fields of an existing jackpotContribution, field will ignore if it is null
     *
     * @param id the id of the jackpotContributionDTO to save.
     * @param jackpotContributionDTO the jackpotContributionDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotContributionDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotContributionDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jackpotContributionDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jackpotContributionDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JackpotContributionDTO> partialUpdateJackpotContribution(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotContributionDTO jackpotContributionDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update JackpotContribution partially : {}, {}", id, jackpotContributionDTO);
        if (jackpotContributionDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotContributionDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotContributionRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JackpotContributionDTO> result = jackpotContributionService.partialUpdate(jackpotContributionDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotContributionDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jackpot-contributions} : get all the jackpotContributions.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of jackpotContributions in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JackpotContributionDTO>> getAllJackpotContributions(
        JackpotContributionCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get JackpotContributions by criteria: {}", criteria);

        Page<JackpotContributionDTO> page = jackpotContributionQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jackpot-contributions/count} : count all the jackpotContributions.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJackpotContributions(JackpotContributionCriteria criteria) {
        LOG.debug("REST request to count JackpotContributions by criteria: {}", criteria);
        return ResponseEntity.ok().body(jackpotContributionQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jackpot-contributions/:id} : get the "id" jackpotContribution.
     *
     * @param id the id of the jackpotContributionDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jackpotContributionDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JackpotContributionDTO> getJackpotContribution(@PathVariable("id") Long id) {
        LOG.debug("REST request to get JackpotContribution : {}", id);
        Optional<JackpotContributionDTO> jackpotContributionDTO = jackpotContributionService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jackpotContributionDTO);
    }

    /**
     * {@code DELETE  /jackpot-contributions/:id} : delete the "id" jackpotContribution.
     *
     * @param id the id of the jackpotContributionDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJackpotContribution(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete JackpotContribution : {}", id);
        jackpotContributionService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
