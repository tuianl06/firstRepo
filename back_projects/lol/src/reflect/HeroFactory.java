package reflect;

import reflect.hero.Camille;
import reflect.hero.Diana;
import reflect.hero.Irelia;

public class HeroFactory {

    public static ISkill getHero(String name) throws Exception {
        ISkill iSkill;

        String classStr = "reflect.hero." + name;
        Class<?> cla = Class.forName(name);
        Object obj = cla.newInstance();
        return (ISkill) obj;

 //       return iSkill;
    }
}
