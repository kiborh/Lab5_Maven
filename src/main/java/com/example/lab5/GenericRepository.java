package com.example.lab5;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GenericRepository<T extends Comparable<T>> {
    private static final Logger log=LoggerFactory.getLogger(GenericRepository.class);
    private final List<T> data=new ArrayList<>();
    private final IdentityExtractor<T> extractor;

    public GenericRepository(IdentityExtractor<T> extractor){
        this.extractor=extractor;
    }

    public void add(T item){
        log.info("Adding: {}", item);
        data.add(item);
    }

    public List<T> getAll(){ return new ArrayList<>(data); }

    public T findByIdentity(String id){
        return data.stream().filter(x->extractor.extract(x).equals(id)).findFirst().orElse(null);
    }

    public List<T> sortByIdentity(String order){
        log.info("Sorting by identity order={}",order);
        Comparator<T> cmp=Comparator.comparing(extractor::extract);
        if(order.equalsIgnoreCase("desc")) cmp=cmp.reversed();
        return data.stream().sorted(cmp).toList();
    }
}
