package lk.techmart.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.techmart.core.model.Product;
import lk.techmart.core.service.ProductService;

import java.util.List;

@Stateless
public class ProductSessionBean implements ProductService {

    @PersistenceContext(unitName = "techmartPU")
    EntityManager em;


    @Override
    public void addProduct(Product product) {
        em.persist(product);
        em.flush();
    }

    @Override
    public List<Product> getProducts() {
        return em.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    @Override
    public Product getProductById(Long id) {
        return em.find(Product.class, id);
    }
}
