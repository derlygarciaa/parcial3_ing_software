package com.derly.parcial_3.repository;

import com.derly.parcial_3.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
/* package com.example.crudfet.repository;

import com.example.crudfet.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioReposiroty extends JpaRepository<Usuario, Long> {
}


package com.example.crudfet.repository;

import com.example.crudfet.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}

 */