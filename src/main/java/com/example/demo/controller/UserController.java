package com.example.demo.controller;

import com.example.demo.entity.Products;
import com.example.demo.service.ProductsService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/user")
@SessionAttributes("cart")
@Controller
public class UserController {
    private ProductsService productsService;

    public UserController(ProductsService productsService) {
        this.productsService = productsService;
    }

    @GetMapping("/products")
    public String products(Model model) {
        List<Products> productsList = productsService.findAll();
        model.addAttribute("productsList", productsList);
        return "user/product-list";
    }

    @GetMapping("/contact-us")
    public String contactUs(Model model) {
        return "user/contact-us";
    }

    @ModelAttribute("cart")
    public List<Products> createCart() {
        return new ArrayList<>();
    }

    @GetMapping("/cart")
    public String viewCart(@ModelAttribute("cart") List<Products> cart, Model model) {
        double totalPrice = cart.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
        model.addAttribute("totalPrice", totalPrice);
        return "user/cart";
    }

    @GetMapping("/add-to-cart")
    public String addToCart(@RequestParam("id") int id, @ModelAttribute("cart") List<Products> cart) {
        Products product = productsService.findById(id);

        if (product != null && product.getQuantity() > 0) {
            // Kiểm tra xem sản phẩm đã có trong giỏ hàng chưa
            boolean existsInCart = false;
            for (Products p : cart) {
                if (p.getId() == id) {
                    p.setQuantity(p.getQuantity() + 1); // Tăng số lượng sản phẩm trong giỏ hàng
                    existsInCart = true;
                    break;
                }
            }

            // Nếu chưa có trong giỏ hàng, thêm sản phẩm với số lượng 1
            if (!existsInCart) {
                Products cartProduct = new Products();
                cartProduct.setId(product.getId());
                cartProduct.setName(product.getName());
                cartProduct.setPrice(product.getPrice());
                cartProduct.setQuantity(1); // Mặc định 1 khi thêm vào giỏ hàng
                cart.add(cartProduct);
            }

            // Cập nhật số lượng trong database (giảm 1)
            product.setQuantity(product.getQuantity() - 1);
            productsService.save(product);
        }

        return "redirect:/user/cart";
    }

    @GetMapping("/remove-from-cart")
    public String removeFromCart(@RequestParam("id") int id, @ModelAttribute("cart") List<Products> cart) {
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).getId()==(id)) {
                Products cartProduct = cart.get(i);

                // Nếu số lượng trong giỏ hàng > 1, chỉ giảm số lượng
                if (cartProduct.getQuantity() > 1) {
                    cartProduct.setQuantity(cartProduct.getQuantity() - 1);
                } else {
                    // Nếu số lượng = 1, xóa sản phẩm khỏi giỏ hàng
                    cart.remove(i);
                }

                // Cập nhật lại số lượng trong database (+1 vì đã lấy đi trước đó)
                Products product = productsService.findById(id);
                if (product != null) {
                    product.setQuantity(product.getQuantity() + 1);
                    productsService.save(product);
                }
                break;
            }
        }
        return "redirect:/user/cart";
    }
    @GetMapping("/product-detail")
    public String productDetail(@RequestParam("id") int id, Model model) {
        Products product = productsService.findById(id);
        model.addAttribute("product", product);
        return "user/product-detail";
    }

}
