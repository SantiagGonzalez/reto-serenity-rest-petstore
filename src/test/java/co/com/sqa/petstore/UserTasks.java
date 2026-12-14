package co.com.sqa.petstore;
import net.serenitybdd.screenplay.*; import net.serenitybdd.screenplay.rest.interactions.*; import static net.serenitybdd.rest.SerenityRest.lastResponse;
public final class UserTasks { private UserTasks(){}
 public static Performable create(UserData u){ return Task.where("crear el usuario #username", Post.to("/user").with(r->r.contentType("application/json").body(u))); }
 public static Performable get(String username){ return Task.where("consultar el usuario #username", Get.resource("/user/{username}").with(r->r.pathParam("username",username))); }
 public static Performable update(String current,UserData u){ return Task.where("actualizar el usuario #username", Put.to("/user/{username}").with(r->r.pathParam("username",current).contentType("application/json").body(u))); }
 public static void ensureStatus(int expected){ if(lastResponse().statusCode()!=expected) throw new AssertionError("Status esperado "+expected+" pero fue "+lastResponse().statusCode()+". Body: "+lastResponse().asString()); } }
