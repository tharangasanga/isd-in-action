package tacos;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
<<<<<<< HEAD
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.test.context.support.WithMockUser;
=======
import org.springframework.context.annotation.Import;
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import tacos.data.IngredientRepository;
import tacos.data.OrderRepository;
import tacos.data.UserRepository;
<<<<<<< HEAD
=======
import tacos.security.SecurityConfig;
import tacos.web.WebConfig;
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655

@WebMvcTest(WebConfig.class)
@Import(SecurityConfig.class)
public class HomeControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private IngredientRepository ingredientRepository;

  @MockitoBean
  private OrderRepository orderRepository;

  @MockitoBean
  private UserRepository userRepository;

<<<<<<< HEAD
  @MockitoBean
  private PasswordEncoder passwordEncoder;

=======
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  @Test
  @WithMockUser
  public void testHomePage() throws Exception {
    mockMvc.perform(get("/"))
      .andExpect(status().isOk())
      .andExpect(view().name("home"))
      .andExpect(content().string(
          containsString("Welcome to...")));
  }

}