package com.sporty.jackpot.controller;

import com.sporty.jackpot.repository.JackpotContributionConfigRepository;
import com.sporty.jackpot.service.JackpotContributionConfigQueryService;
import com.sporty.jackpot.service.JackpotContributionConfigService;
import com.sporty.jackpot.service.criteria.JackpotContributionConfigCriteria;
import com.sporty.jackpot.service.dto.JackpotContributionConfigDTO;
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
 * REST controller for managing {@link com.sporty.jackpot.model.JackpotContributionConfig}.
 */
@RestController
@RequestMapping("/api/jackpot-contribution-configs")
public class JackpotContributionConfigResource {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotContributionConfigResource.class);

    private static final String ENTITY_NAME = "jackpotContributionConfig";

    @Value("${spring.application.name}")
    private String applicationName;

    private final JackpotContributionConfigService jackpotContributionConfigService;

    private final JackpotContributionConfigRepository jackpotContributionConfigRepository;

    private final JackpotContributionConfigQueryService jackpotContributionConfigQueryService;

    public JackpotContributionConfigResource(
        JackpotContributionConfigService jackpotContributionConfigService,
        JackpotContributionConfigRepository jackpotContributionConfigRepository,
        JackpotContributionConfigQueryService jackpotContributionConfigQueryService
    ) {
        this.jackpotContributionConfigService = jackpotContributionConfigService;
        this.jackpotContributionConfigRepository = jackpotContributionConfigRepository;
        this.jackpotContributionConfigQueryService = jackpotContributionConfigQueryService;
    }

    /**
     * {@code POST  /jackpot-contribution-configs} : Create a new jackpotContributionConfig.
     *
     * @param jackpotContributionConfigDTO the jackpotContributionConfigDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jackpotContributionConfigDTO, or with status {@code 400 (Bad Request)} if the jackpotContributionConfig has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JackpotContributionConfigDTO> createJackpotContributionConfig(
        @RequestBody JackpotContributionConfigDTO jackpotContributionConfigDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save JackpotContributionConfig : {}", jackpotContributionConfigDTO);
        if (jackpotContributionConfigDTO.getId() != null) {
            throw new BadRequestAlertException("A new jackpotContributionConfig cannot already have an ID", ENTITY_NAME, "idexists");
        }
        /** TODO We need a way to verify the tuples are according to the rules when configs are created/updated
         * i.
         * Fixed contribution as a percentage of the Bet Amount.
         * ii.
         * Variable contribution as a percentage of the Bet Amount.
         * In the beginning the contribution is bigger and over time it becomes lower
         * at fixed rate as the jackpot pool increases.
         */

        jackpotContributionConfigDTO = jackpotContributionConfigService.save(jackpotContributionConfigDTO);
        return ResponseEntity.created(new URI("/api/jackpot-contribution-configs/" + jackpotContributionConfigDTO.getId()))
            .headers(
                HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jackpotContributionConfigDTO.getId().toString())
            )
            .body(jackpotContributionConfigDTO);
    }

    /**
     * {@code PUT  /jackpot-contribution-configs/:id} : Updates an existing jackpotContributionConfig.
     *
     * @param id the id of the jackpotContributionConfigDTO to save.
     * @param jackpotContributionConfigDTO the jackpotContributionConfigDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotContributionConfigDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotContributionConfigDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jackpotContributionConfigDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JackpotContributionConfigDTO> updateJackpotContributionConfig(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotContributionConfigDTO jackpotContributionConfigDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update JackpotContributionConfig : {}, {}", id, jackpotContributionConfigDTO);
        if (jackpotContributionConfigDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotContributionConfigDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotContributionConfigRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jackpotContributionConfigDTO = jackpotContributionConfigService.update(jackpotContributionConfigDTO);
        return ResponseEntity.ok()
            .headers(
                HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotContributionConfigDTO.getId().toString())
            )
            .body(jackpotContributionConfigDTO);
    }

    /**
     * {@code PATCH  /jackpot-contribution-configs/:id} : Partial updates given fields of an existing jackpotContributionConfig, field will ignore if it is null
     *
     * @param id the id of the jackpotContributionConfigDTO to save.
     * @param jackpotContributionConfigDTO the jackpotContributionConfigDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotContributionConfigDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotContributionConfigDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jackpotContributionConfigDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jackpotContributionConfigDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JackpotContributionConfigDTO> partialUpdateJackpotContributionConfig(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotContributionConfigDTO jackpotContributionConfigDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update JackpotContributionConfig partially : {}, {}", id, jackpotContributionConfigDTO);
        if (jackpotContributionConfigDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotContributionConfigDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotContributionConfigRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JackpotContributionConfigDTO> result = jackpotContributionConfigService.partialUpdate(jackpotContributionConfigDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotContributionConfigDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jackpot-contribution-configs} : get all the jackpotContributionConfigs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of jackpotContributionConfigs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JackpotContributionConfigDTO>> getAllJackpotContributionConfigs(
        JackpotContributionConfigCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get JackpotContributionConfigs by criteria: {}", criteria);

        Page<JackpotContributionConfigDTO> page = jackpotContributionConfigQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jackpot-contribution-configs/count} : count all the jackpotContributionConfigs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJackpotContributionConfigs(JackpotContributionConfigCriteria criteria) {
        LOG.debug("REST request to count JackpotContributionConfigs by criteria: {}", criteria);
        return ResponseEntity.ok().body(jackpotContributionConfigQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jackpot-contribution-configs/:id} : get the "id" jackpotContributionConfig.
     *
     * @param id the id of the jackpotContributionConfigDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jackpotContributionConfigDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JackpotContributionConfigDTO> getJackpotContributionConfig(@PathVariable("id") Long id) {
        LOG.debug("REST request to get JackpotContributionConfig : {}", id);
        Optional<JackpotContributionConfigDTO> jackpotContributionConfigDTO = jackpotContributionConfigService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jackpotContributionConfigDTO);
    }

    /**
     * {@code DELETE  /jackpot-contribution-configs/:id} : delete the "id" jackpotContributionConfig.
     *
     * @param id the id of the jackpotContributionConfigDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJackpotContributionConfig(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete JackpotContributionConfig : {}", id);
        jackpotContributionConfigService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
