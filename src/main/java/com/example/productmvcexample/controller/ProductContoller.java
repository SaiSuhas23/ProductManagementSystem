package com.example.productmvcexample.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.productmvcexample.model.Product;
import com.example.productmvcexample.service.ProductService;


@Controller
public class ProductContoller 
{
	@Autowired
	ProductService productService;
	
	
	@GetMapping("/")
	public String getHome()
	{
		return "home";
	}
	
	@GetMapping("/productform")
	public String homeForm(Model model)
	{
		Product product = new Product();
		
		model.addAttribute("product", product);
		
		return "add-product";
	}
	
	
	@GetMapping("/products")
	public String getAddProductForm(Model model)
	{
		Product product = new Product();
		
		model.addAttribute("product", product);
		
		return "add-productform";
	}
	
	
	
    @PostMapping("/product/save")
    public String saveProduct(@ModelAttribute Product product) 
    {
        productService.addProduct(product);
        return "redirect:/productList";
    }
    
    
    @GetMapping("/edit-product/{id}")
	public String getEdit(@PathVariable("id") Long id, Model model)
	{
		Product product = productService.getProductById(id);
		
		model.addAttribute("product", product);
		
		return "add-productform";
		
	}
	
	@PostMapping("/product/update")
	public String updateProduct(@ModelAttribute Product product)
	{
		productService.updateProduct(product);
		
		return "redirect:/productList";
	}
	
	
	@GetMapping("/productList")
	public String getproductList(Model model)
	{
		List<Product> products = productService.getproductList();
		
		model.addAttribute("products", products);
		
		return "product-list";
	}
	
	
	@GetMapping("/about")
	public String getAboutUs()
	{
		return "aboutus";
	}
	
	
	@GetMapping("/contact")
	public String getContactUs()
	{
		return "contactus";
	}
	
	
	@GetMapping("/search")
	public String serachById(@RequestParam("query") Long id, Model model)
	{
		Optional<Product> product = productService.serachById(id);
		
	    if (product.isPresent()) 
	    {
	        model.addAttribute("product", product.get());
	    } 
	    else 
	    {
	        model.addAttribute("error", "Product not found");
	    }
	    
		return "search";
		
	}
	
	
	@GetMapping("/delete-product/{id}")
	public String deleteById(@PathVariable("id") Long id, RedirectAttributes redirectAttributes)
	{
		productService.deleteById(id);
		
		return "redirect:/productList";
	}
}
