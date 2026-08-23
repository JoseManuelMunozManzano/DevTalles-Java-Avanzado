package com.jmunoz.sec05.repository;

import com.jmunoz.sec05.exceptions.InvalidProductException;
import com.jmunoz.sec05.exceptions.ProductNotFoundException;
import com.jmunoz.sec05.interfaces.ProductRepository;
import com.jmunoz.sec05.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepositoryServices implements ProductRepository {

    private final List<Product> products = new ArrayList<>();

    @Override
    public List<Product> findAll() throws InvalidProductException {
        if (products.isEmpty()) {
            throw new InvalidProductException("La lista está vacía");
        }

        return new ArrayList<>(products);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    @Override
    public void save(Product product) {
        products.add(product);
    }

    // Lo hacemos así porque QUEREMOS modificar la lista original.
    // Pero esto rompe con el principio de función pura (inmutabilidad) de la
    // programación funcional.
    @Override
    public void delete(Long id) {
        products.removeIf(product -> product.getId().equals(id));
    }

    @Override
    public void update(Optional<Product> product) throws ProductNotFoundException {
        if (product.isPresent()) {
            Long idToUpdate = product.get().getId();
            int index = findIndexById(idToUpdate);
            if (index != -1) {
                products.set(index, product.get());
            } else {
                throw new ProductNotFoundException("El producto que quiere actualizar no existe");
            }
        } else {
            throw new ProductNotFoundException("El producto que quiere actualizar no existe");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return products.stream().anyMatch(product -> product.getId().equals(id));
    }

    private int findIndexById(Long id) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
