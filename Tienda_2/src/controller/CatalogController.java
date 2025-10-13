// CatalogController.java
package controller;

import java.util.Set;

import model.flyweight.ProductType;
import service.CatalogService;
import view.dto.AddProductRequest;

public class CatalogController {
    private final CatalogService catalog;

    public CatalogController(CatalogService catalog) { this.catalog = catalog; }

    public void seed() { catalog.ensureSampleCatalog(); }

    public void addProductType(AddProductRequest req) {
        catalog.addType(req.key(), req.brand(), req.model(), req.imageId(), req.specs(), req.basePrice());
    }

    public boolean exists(String typeKey) { return catalog.exists(typeKey); }

    // NUEVO: listar keys para poblar el combo
    public Set<String> listTypeKeys() { return catalog.listKeys(); }

    // NUEVO: obtener el ProductType para mostrar detalles en la tabla
    public ProductType getType(String key) { return catalog.get(key); }
}
