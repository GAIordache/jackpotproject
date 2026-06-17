package com.sporty.jackpot.controller;

import com.sporty.jackpot.repository.JackpotRewardConfigRepository;
import com.sporty.jackpot.service.JackpotRewardConfigQueryService;
import com.sporty.jackpot.service.JackpotRewardConfigService;
import com.sporty.jackpot.service.criteria.JackpotRewardConfigCriteria;
import com.sporty.jackpot.service.dto.JackpotRewardConfigDTO;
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
 * REST controller for managing {@link com.sporty.jackpot.model.JackpotRewardConfig}.
 */
@RestController
@RequestMapping("/api/jackpot-reward-configs")
public class JackpotRewardConfigResource {

    private static final Logger LOG = LoggerFactory.getLogger(JackpotRewardConfigResource.class);

    private static final String ENTITY_NAME = "jackpotRewardConfig";

    @Value("${spring.application.name}")
    private String applicationName;

    private final JackpotRewardConfigService jackpotRewardConfigService;

    private final JackpotRewardConfigRepository jackpotRewardConfigRepository;

    private final JackpotRewardConfigQueryService jackpotRewardConfigQueryService;

    public JackpotRewardConfigResource(
        JackpotRewardConfigService jackpotRewardConfigService,
        JackpotRewardConfigRepository jackpotRewardConfigRepository,
        JackpotRewardConfigQueryService jackpotRewardConfigQueryService
    ) {
        this.jackpotRewardConfigService = jackpotRewardConfigService;
        this.jackpotRewardConfigRepository = jackpotRewardConfigRepository;
        this.jackpotRewardConfigQueryService = jackpotRewardConfigQueryService;
    }

    /**
     * {@code POST  /jackpot-reward-configs} : Create a new jackpotRewardConfig.
     *
     * @param jackpotRewardConfigDTO the jackpotRewardConfigDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new jackpotRewardConfigDTO, or with status {@code 400 (Bad Request)} if the jackpotRewardConfig has already an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    public ResponseEntity<JackpotRewardConfigDTO> createJackpotRewardConfig(@RequestBody JackpotRewardConfigDTO jackpotRewardConfigDTO)
        throws URISyntaxException {
        LOG.debug("REST request to save JackpotRewardConfig : {}", jackpotRewardConfigDTO);
        if (jackpotRewardConfigDTO.getId() != null) {
            throw new BadRequestAlertException("A new jackpotRewardConfig cannot already have an ID", ENTITY_NAME, "idexists");
        }

        /** TODO We need a way to verify the tuples are according to the rules when configs are created/updated
         * c.
         * Fixed chance for a reward as a percentage.
         * d.
         * Variable chance as a percentage. In the beginning the chance for reward
         * is smaller and over time it becomes bigger as the jackpot pool increases.
         * If the jackpot pool hits a limit, then the chance becomes 100%.
         */
        jackpotRewardConfigDTO = jackpotRewardConfigService.save(jackpotRewardConfigDTO);
        return ResponseEntity.created(new URI("/api/jackpot-reward-configs/" + jackpotRewardConfigDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, true, ENTITY_NAME, jackpotRewardConfigDTO.getId().toString()))
            .body(jackpotRewardConfigDTO);
    }

    /**
     * {@code PUT  /jackpot-reward-configs/:id} : Updates an existing jackpotRewardConfig.
     *
     * @param id the id of the jackpotRewardConfigDTO to save.
     * @param jackpotRewardConfigDTO the jackpotRewardConfigDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotRewardConfigDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotRewardConfigDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the jackpotRewardConfigDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JackpotRewardConfigDTO> updateJackpotRewardConfig(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotRewardConfigDTO jackpotRewardConfigDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update JackpotRewardConfig : {}, {}", id, jackpotRewardConfigDTO);
        if (jackpotRewardConfigDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotRewardConfigDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotRewardConfigRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        jackpotRewardConfigDTO = jackpotRewardConfigService.update(jackpotRewardConfigDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotRewardConfigDTO.getId().toString()))
            .body(jackpotRewardConfigDTO);
    }

    /**
     * {@code PATCH  /jackpot-reward-configs/:id} : Partial updates given fields of an existing jackpotRewardConfig, field will ignore if it is null
     *
     * @param id the id of the jackpotRewardConfigDTO to save.
     * @param jackpotRewardConfigDTO the jackpotRewardConfigDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated jackpotRewardConfigDTO,
     * or with status {@code 400 (Bad Request)} if the jackpotRewardConfigDTO is not valid,
     * or with status {@code 404 (Not Found)} if the jackpotRewardConfigDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the jackpotRewardConfigDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    public ResponseEntity<JackpotRewardConfigDTO> partialUpdateJackpotRewardConfig(
        @PathVariable(value = "id", required = false) final Long id,
        @RequestBody JackpotRewardConfigDTO jackpotRewardConfigDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partial update JackpotRewardConfig partially : {}, {}", id, jackpotRewardConfigDTO);
        if (jackpotRewardConfigDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, jackpotRewardConfigDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!jackpotRewardConfigRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<JackpotRewardConfigDTO> result = jackpotRewardConfigService.partialUpdate(jackpotRewardConfigDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, true, ENTITY_NAME, jackpotRewardConfigDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /jackpot-reward-configs} : get all the jackpotRewardConfigs.
     *
     * @param pageable the pagination information.
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of jackpotRewardConfigs in body.
     */
    @GetMapping("")
    public ResponseEntity<List<JackpotRewardConfigDTO>> getAllJackpotRewardConfigs(
        JackpotRewardConfigCriteria criteria,
        @org.springdoc.core.annotations.ParameterObject Pageable pageable
    ) {
        LOG.debug("REST request to get JackpotRewardConfigs by criteria: {}", criteria);

        Page<JackpotRewardConfigDTO> page = jackpotRewardConfigQueryService.findByCriteria(criteria, pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /jackpot-reward-configs/count} : count all the jackpotRewardConfigs.
     *
     * @param criteria the criteria which the requested entities should match.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the count in body.
     */
    @GetMapping("/count")
    public ResponseEntity<Long> countJackpotRewardConfigs(JackpotRewardConfigCriteria criteria) {
        LOG.debug("REST request to count JackpotRewardConfigs by criteria: {}", criteria);
        return ResponseEntity.ok().body(jackpotRewardConfigQueryService.countByCriteria(criteria));
    }

    /**
     * {@code GET  /jackpot-reward-configs/:id} : get the "id" jackpotRewardConfig.
     *
     * @param id the id of the jackpotRewardConfigDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the jackpotRewardConfigDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JackpotRewardConfigDTO> getJackpotRewardConfig(@PathVariable("id") Long id) {
        LOG.debug("REST request to get JackpotRewardConfig : {}", id);
        Optional<JackpotRewardConfigDTO> jackpotRewardConfigDTO = jackpotRewardConfigService.findOne(id);
        return ResponseUtil.wrapOrNotFound(jackpotRewardConfigDTO);
    }

    /**
     * {@code DELETE  /jackpot-reward-configs/:id} : delete the "id" jackpotRewardConfig.
     *
     * @param id the id of the jackpotRewardConfigDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJackpotRewardConfig(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete JackpotRewardConfig : {}", id);
        jackpotRewardConfigService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, true, ENTITY_NAME, id.toString()))
            .build();
    }
}
