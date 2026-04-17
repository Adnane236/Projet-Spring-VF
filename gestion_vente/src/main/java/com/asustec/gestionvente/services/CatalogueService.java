package com.asustec.gestionvente.services;

import com.asustec.gestionvente.dto.ProduitCatalogueDTO;
import com.asustec.gestionvente.dto.ProduitPrixDTO;
import com.asustec.gestionvente.dto.ProduitStockDTO;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class CatalogueService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${commercial.service.url}")
    private String commercialServiceUrl;

    @Value("${stock.service.url}")
    private String stockServiceUrl;

    // ------------------------------------------------------------------------------------
    // 1) Récupération du catalogue fusionné Commercial + Stock
    // ------------------------------------------------------------------------------------
    public List<ProduitCatalogueDTO> getCatalogueProduits() {

        String commercialUrl = commercialServiceUrl + "/api/commercial/produits";
        String stockUrl = stockServiceUrl + "/api/stock/produits";

        ProduitPrixDTO[] produitsPrix =
                restTemplate.getForObject(commercialUrl, ProduitPrixDTO[].class);

        ProduitStockDTO[] produitsStock =
                restTemplate.getForObject(stockUrl, ProduitStockDTO[].class);

        List<ProduitCatalogueDTO> catalogue = new ArrayList<>();

        for(ProduitPrixDTO prix : produitsPrix) {

            int qte = 0;

            for (ProduitStockDTO st : produitsStock) {
                if (st.getCodeProduit().equals(prix.getCode())) {
                    qte = st.getQuantiteDisponible();
                }
            }

            catalogue.add(new ProduitCatalogueDTO(
                    prix.getCode(),
                    prix.getLibelle(),
                    prix.getPrixUnitaire(),
                    qte
            ));
        }

        return catalogue;
    }

    // ------------------------------------------------------------------------------------
    // 2) Récupération d’un produit précis (prix uniquement)
    // ------------------------------------------------------------------------------------
    public ProduitPrixDTO getProduitPrix(String code) {

        String commercialUrl = commercialServiceUrl + "/api/commercial/produits";

        ProduitPrixDTO[] produitsPrix =
                restTemplate.getForObject(commercialUrl, ProduitPrixDTO[].class);

        for (ProduitPrixDTO p : produitsPrix) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }

        return null;
    }
}
