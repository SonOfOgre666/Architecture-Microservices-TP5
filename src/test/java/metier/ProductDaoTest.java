package metier;

import dao.IDao;
import entities.Product;
import entities.Category;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.transaction.annotation.Transactional;
import util.HibernateConfig;

import static org.junit.Assert.*;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(classes = HibernateConfig.class)
@Transactional
public class ProductDaoTest {

    @Autowired
    @Qualifier("productDaoImpl")
    private IDao<Product> productDao;

    @Autowired
    @Qualifier("categoryDaoImpl")
    private IDao<Category> categoryDao;

    @Test
    public void testCreateProduct() {
        Category category = new Category();
        category.setName("Test Category");
        categoryDao.create(category);

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(50.0);
        product.setCategory(category);

        boolean result = productDao.create(product);
        assertTrue(result);
        assertNotNull(product.getId());
    }

    @Test
    public void testFindById() {
        Category category = new Category();
        category.setName("Test Category");
        categoryDao.create(category);

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(50.0);
        product.setCategory(category);
        productDao.create(product);

        Product found = productDao.findById(product.getId());
        assertNotNull(found);
        assertEquals("Test Product", found.getName());
    }

    @Test
    public void testUpdateProduct() {
        Category category = new Category();
        category.setName("Test Category");
        categoryDao.create(category);

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(50.0);
        product.setCategory(category);
        productDao.create(product);

        product.setPrice(60.0);
        boolean result = productDao.update(product);
        assertTrue(result);

        Product updated = productDao.findById(product.getId());
        assertEquals(60.0, updated.getPrice(), 0.01);
    }

    @Test
    public void testDeleteProduct() {
        Category category = new Category();
        category.setName("Test Category");
        categoryDao.create(category);

        Product product = new Product();
        product.setName("Test Product");
        product.setPrice(50.0);
        product.setCategory(category);
        productDao.create(product);

        boolean result = productDao.delete(product);
        assertTrue(result);

        Product deleted = productDao.findById(product.getId());
        assertNull(deleted);
    }

    @Test
    public void testFindAll() {
        Category category = new Category();
        category.setName("Test Category");
        categoryDao.create(category);

        Product product1 = new Product();
        product1.setName("Product 1");
        product1.setPrice(10.0);
        product1.setCategory(category);
        productDao.create(product1);

        Product product2 = new Product();
        product2.setName("Product 2");
        product2.setPrice(20.0);
        product2.setCategory(category);
        productDao.create(product2);

        java.util.List<Product> products = productDao.findAll();
        assertTrue(products.size() >= 2);
    }
}