package runner;


import com.intuit.karate.junit5.Karate;

class UsersTest {

    @Karate.Test
    Karate testSingle() {
        return Karate.run("classpath:features/test.feature");
    }

}
