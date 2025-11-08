package ma.ensaf.controllers.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import ma.ensaf.dao.CategorieRepository;
import ma.ensaf.dao.FournisseurRepository;
import ma.ensaf.dao.ProduitRepository;
import ma.ensaf.dao.TagRepository;
import ma.ensaf.model.Produit;

@Controller
public class ProduitWebController {

	@Autowired
	private ProduitRepository produitRepository;

	@Autowired
	private CategorieRepository categorieRepository;

	@Autowired
	private FournisseurRepository fournisseurRepository;

	@Autowired
	private TagRepository tagRepository;

	// Page d'accueil - Liste des produits
	@GetMapping("/")
	public String home() {
		return "redirect:/produits";
	}

	@GetMapping("/produits")
	public String listProduits(Model model) {
		model.addAttribute("produits", produitRepository.findAll());
		return "produits/list";
	}

	// Détail d'un produit
	@GetMapping("/produits/{id}")
	public String showProduit(@PathVariable Long id, Model model) {
		produitRepository.findById(id).ifPresent(produit -> {
			model.addAttribute("produit", produit);
		});
		return "produits/detail";
	}

	// Formulaire d'ajout de produit
	@GetMapping("/produits/new")
	public String newProduitForm(Model model) {
		model.addAttribute("produit", new Produit());
		model.addAttribute("categories", categorieRepository.findAll());
		model.addAttribute("fournisseurs", fournisseurRepository.findAll());
		model.addAttribute("tags", tagRepository.findAll());
		return "produits/form";
	}

	// Formulaire de modification de produit
	@GetMapping("/produits/edit/{id}")
	public String editProduitForm(@PathVariable Long id, Model model) {
		produitRepository.findById(id).ifPresent(produit -> {
			model.addAttribute("produit", produit);
			model.addAttribute("categories", categorieRepository.findAll());
			model.addAttribute("fournisseurs", fournisseurRepository.findAll());
			model.addAttribute("tags", tagRepository.findAll());
		});
		return "produits/form";
	}

	// Liste des catégories
	@GetMapping("/categories")
	public String listCategories(Model model) {
		model.addAttribute("categories", categorieRepository.findAll());
		return "categories/list";
	}

	// Liste des fournisseurs
	@GetMapping("/fournisseurs")
	public String listFournisseurs(Model model) {
		model.addAttribute("fournisseurs", fournisseurRepository.findAll());
		return "fournisseurs/list";
	}

	// Liste des tags
	@GetMapping("/tags")
	public String listTags(Model model) {
		model.addAttribute("tags", tagRepository.findAll());
		return "tags/list";
	}
}