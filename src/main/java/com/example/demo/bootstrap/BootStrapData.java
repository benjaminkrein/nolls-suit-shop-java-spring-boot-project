package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(outsourcedPartRepository.count() == 0 && productRepository.count() == 0) {
            //Task E: Add sample inventory for five suit parts
            OutsourcedPart jackets = new OutsourcedPart(); //create an object from the OutsourcedPart class
            jackets.setName("Jackets"); //set the values
            jackets.setInv(100);
            jackets.setPrice(399.99);
            jackets.setMinInv(1);
            jackets.setMaxInv(100);
            outsourcedPartRepository.save(jackets); //save to repository

            OutsourcedPart pants = new OutsourcedPart(); //create an object from the OutsourcedPart class
            pants.setName("Pants"); //set the values
            pants.setInv(100);
            pants.setPrice(199.99);
            pants.setMinInv(1);
            pants.setMaxInv(100);
            outsourcedPartRepository.save(pants); //save to repository

            OutsourcedPart shirts = new OutsourcedPart(); //create an object from the OutsourcedPart class
            shirts.setName("Shirts"); //set the values
            shirts.setInv(100);
            shirts.setPrice(99.99);
            shirts.setMinInv(1);
            shirts.setMaxInv(100);
            outsourcedPartRepository.save(shirts); //save to repository

            OutsourcedPart neckwear = new OutsourcedPart(); //create an object from the OutsourcedPart class
            neckwear.setName("Neckwear"); //set the values
            neckwear.setInv(100);
            neckwear.setPrice(69.99);
            neckwear.setMinInv(1);
            neckwear.setMaxInv(100);
            outsourcedPartRepository.save(neckwear); //save to repository

            OutsourcedPart vests = new OutsourcedPart(); //create an object from the OutsourcedPart class
            vests.setName("Vests"); //set the values
            vests.setInv(100);
            vests.setPrice(249.99);
            vests.setMinInv(1);
            vests.setMaxInv(100);
            outsourcedPartRepository.save(vests); //save to repository

            //Task E: Add sample inventory for five suit products
            Product businessSuit = new Product("Business Suits", 1799.99, 20); //create an object from the Product class
            productRepository.save(businessSuit); //save to repository

            Product casualSuit = new Product("Casual Suits", 1599.99, 20); //create an object from the Product class
            productRepository.save(casualSuit); //save to repository

            Product formalSuit = new Product("Formal Suits", 1999.99, 20); //create an object from the Product class
            productRepository.save(formalSuit); //save to repository

            Product vacationSuit = new Product("Vacation Suits", 1499.99, 20); //create an object from the Product class
            productRepository.save(vacationSuit); //save to repository

            Product weddingSuit = new Product("Wedding Suits", 1899.99, 20); //create an object from the Product class
            productRepository.save(weddingSuit); //save to repository

            List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for (OutsourcedPart part : outsourcedParts) {
                System.out.println(part.getName() + " " + part.getCompanyName());
            }
           /*
            OutsourcedPart o= new OutsourcedPart();
            o.setCompanyName("Western Governors University");
            o.setName("out test");
            o.setInv(5);
            o.setPrice(20.0);
            o.setId(100L);
            outsourcedPartRepository.save(o);
            OutsourcedPart thePart=null;
            List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
            for(OutsourcedPart part:outsourcedParts){
                if(part.getName().equals("out test"))thePart=part;
            }

            System.out.println(thePart.getCompanyName());
            */
        }
        //log to console
        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products: " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts: " + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}
