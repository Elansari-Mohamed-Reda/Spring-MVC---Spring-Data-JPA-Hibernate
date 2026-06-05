# TP : Gestion d'un Catalogue de Produits avec Spring MVC et Spring Data JPA

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring](https://img.shields.io/badge/Spring-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)



## Objectif du Projet
Ce projet a pour objectif de concevoir une application web complète permettant de gérer un inventaire de produits. Il illustre la mise en œuvre de l'architecture **MVC** (Modèle-Vue-Contrôleur) avec **Spring Boot**, la persistance des données avec **Spring Data JPA** et la création d'une interface utilisateur moderne avec **Thymeleaf** et **Bootstrap 5**.

<p align="center">
  <img src="src/main/resources/images/1.jpg" width="80%" />
</p>

<p align="center">
  <img src="src/main/resources/images/2.jpg" width="80%" />
</p>

---

## Table des matières
1. [Technologies](#architecture-et-technologies)
2. [Conception de la Couche Modèle (Entity)](#1-conception-de-la-couche-modèle-entity)
3. [Couche Accès aux Données (DAO - Repository)](#2-couche-accès-aux-données-dao---repository)
4. [Couche Web (Controller)](#3-couche-web-controller)
5. [Interface Utilisateur (Vue Thymeleaf)](#4-interface-utilisateur-vue-thymeleaf)
6. [Fonctionnalités Avancées : Recherche et Filtrage](#5-fonctionnalités-avancées--recherche-et-filtrage)

---

## Technologies

L'application repose sur une architecture en couches pour assurer une séparation nette des responsabilités :
- **Backend** : Java 21, Spring Boot 3, Spring Data JPA.
- **Base de données** : H2 Database (moteur en mémoire).
- **Frontend** : Thymeleaf, Bootstrap 5.3, Bootstrap Icons.
- **Outils** : Lombok pour la réduction du code technique (boilerplate).

---

## 1. Conception de la couche Modèle (Entity)

La classe `Product` représente la structure des données stockées en base de données. L'utilisation de Lombok permet de générer automatiquement les getters, setters et le design pattern Builder.

```java
@Entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "PRODUCTS")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double price;
    private int quantity;
}
```

---

## 2. Couche Accès aux Données (DAO - Repository)

L'interface `ProductRepository` utilise Spring Data JPA pour gérer les opérations CRUD. Une méthode personnalisée a été ajoutée pour permettre le filtrage des produits par nom.

```java
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContains(String keyword);
}
```

---

## 3. Couche Web (Controller)

Le `ProductController` fait le lien entre le modèle et la vue. Il gère les requêtes de consultation, de filtrage et de suppression.

**Logique d'affichage et de filtrage :**
```java
@GetMapping("/index")
public String index(Model model, @RequestParam(name = "keyword", defaultValue = "") String keyword) {
    List<Product> products;
    if(keyword.isEmpty()){
        products = productRepository.findAll();
    }else {
        products = productRepository.findByNameContains(keyword);
    }

    model.addAttribute("productList", products);
    model.addAttribute("keyword", keyword);
    return "products";
}
```

**Logique de suppression :**
```java
@GetMapping("/delete")
public String delete(@RequestParam(name = "id") Long id) {
    productRepository.deleteById(id);
    return "redirect:/index";
}
```

---

## 4. Interface Utilisateur (Vue Thymeleaf)

L'interface a été conçue pour offrir une expérience utilisateur "Premium". Elle utilise une carte (Card) stylisée, des polices modernes (Inter) et des badges de couleur pour l'état des stocks.

**Aperçu du code de la table :**
```html
<div class="card-table">
    <table class="table mb-0">
        <thead>
            <tr>
                <th>ID</th> <th>PRODUIT</th> <th>PRIX</th> <th>STOCK</th> <th class="text-end">ACTIONS</th>
            </tr>
        </thead>
        <tbody>
            <tr th:each="p:${productList}">
                <td class="text-id" th:text="'#' + ${p.id}"></td>
                <td class="product-name" th:text="${p.name}"></td>
                <td th:text="${#numbers.formatDecimal(p.price, 1, 2) + ' €'}"></td>
                <td>
                    <span th:class="${p.quantity > 10} ? 'badge-stock stock-green' : 'badge-stock stock-red'"
                          th:text="${p.quantity} + ' unités'"></span>
                </td>
                <td class="text-end">
                    <a onclick="return confirm('Etes vous sure ?')" class="btn-delete" th:href="@{/delete(id=${p.id}, keyword=${keyword})}">
                        <i class="bi bi-trash3"></i>
                    </a>
                </td>
            </tr>
        </tbody>
    </table>
</div>
```

---

## 5. Fonctionnalités Avancées : Recherche et Filtrage

La recherche est implémentée via un formulaire HTML simple utilisant la méthode `GET`. Cela permet de passer le mot-clé directement dans l'URL, rendant les résultats de recherche partageables.

**Barre de recherche :**
- Design arrondi avec icône de loupe intégrée.
- Conservation du mot-clé dans le champ après le rechargement de la page via `th:value="${keyword}"`.
---

## Conclusion
Ce TP a permis de démontrer la puissance de Spring Boot pour créer rapidement une application web robuste. Nous avons mis en pratique :
1. Le mapping objet-relationnel avec **JPA**.
2. La gestion dynamique des vues avec **Thymeleaf**.
3. La communication entre les couches via l'**Injection de Dépendances**.
4. La création d'un design UI moderne et ergonomique.