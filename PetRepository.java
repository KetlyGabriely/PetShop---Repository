package com.ControlePetShop.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ControlePetShop.Entity.Pet;

public interface PetRepository extends JpaRepository<Pet, Long>{

}
