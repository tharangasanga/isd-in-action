package tacos.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import lombok.extern.slf4j.Slf4j;
import tacos.TacoOrder;

<<<<<<< HEAD


@Slf4j 
=======
@Slf4j
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
@Controller
@RequestMapping("/cart")
@SessionAttributes("tacoOrder")
public class CartController {

  @ModelAttribute(name = "tacoOrder")
  public TacoOrder order() {
    return new TacoOrder();
  }

  @GetMapping
  public String showCart(@ModelAttribute("tacoOrder") TacoOrder tacoOrder) {
<<<<<<< HEAD
    log.info("Viewing card with {} tacos", tacoOrder.getTacos().size());
=======
    log.info("Viewing cart with {} tacos", tacoOrder.getTacos().size());
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
    return "cart";
  }

  @PostMapping("/remove")
  public String removeTaco(
<<<<<<< HEAD
    @RequestParam("index") int index, 
    @ModelAttribute("tacoOrder") TacoOrder tacoOrder) {
  tacoOrder.removeTaco(index);
  log.info("Removed taco at index {}. Remaining: {} ", index, tacoOrder.getTacos().size());
  return "redirect:/cart";
    } 
  }
  


  
=======
      @RequestParam("index") int index,
      @ModelAttribute("tacoOrder") TacoOrder tacoOrder) {
    tacoOrder.removeTaco(index);
    log.info("Removed taco at index {}. Remaining: {}", index, tacoOrder.getTacos().size());
    return "redirect:/cart";
  }
}
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
