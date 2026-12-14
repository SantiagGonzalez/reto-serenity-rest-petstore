package co.com.sqa.petstore;
import net.serenitybdd.junit5.SerenityJUnit5Extension; import net.serenitybdd.screenplay.*; import net.serenitybdd.screenplay.rest.abilities.CallAnApi; import org.junit.jupiter.api.*; import org.junit.jupiter.api.extension.ExtendWith; import java.util.*; import static net.serenitybdd.rest.SerenityRest.lastResponse; import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(SerenityJUnit5Extension.class) @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PetstoreUserTest { static Actor tester; static Map<String,UserData> data;
 @BeforeAll static void setup(){ tester=Actor.named("Tester de API").whoCan(CallAnApi.at(System.getProperty("baseUrl","https://petstore.swagger.io/v2"))); data=ExcelDataReader.read("/data/usuarios.xlsx"); }
 @Test @Order(1) void crearUsuario(){ UserData u=data.get("crear"); tester.attemptsTo(UserTasks.create(u)); UserTasks.ensureStatus(200); }
 @Test @Order(2) void obtenerUsuario(){ UserData u=data.get("crear"); tester.attemptsTo(UserTasks.get(u.username())); UserTasks.ensureStatus(200); assertEquals(u.username(),lastResponse().jsonPath().getString("username")); }
 @Test @Order(3) void actualizarUsuario(){ UserData original=data.get("crear"), actualizado=data.get("actualizar"); tester.attemptsTo(UserTasks.update(original.username(),actualizado)); UserTasks.ensureStatus(200); tester.attemptsTo(UserTasks.get(actualizado.username())); UserTasks.ensureStatus(200); assertEquals(actualizado.email(),lastResponse().jsonPath().getString("email")); }
 @Test @Order(4) void usuarioInexistente(){ tester.attemptsTo(UserTasks.get("usuario_que_no_existe_987654321")); assertEquals(404,lastResponse().statusCode()); } }
