package com.programming.techie;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ContactManagerTest {
    @BeforeAll
    public static void setUpAll(){
        System.out.println("should Print before all");
    }
    @BeforeEach
    public void setUp(){
        cm=new ContactManager();
    }
    ContactManager cm;

    @Test
    public void shouldCreateContact(){
        cm.addContact("john","Doe","0123456789");
        Assertions.assertFalse(cm.getAllContacts().isEmpty());
        Assertions.assertEquals(1,cm.getAllContacts().size());
        Assertions.assertTrue(cm.getAllContacts().stream().filter(
                contact -> contact.getFirstName().equals("john") &&
                        contact.getLastName().equals("Doe") &&
                        contact.getPhoneNumber().equals("0123456789")
        ).findAny().isPresent()
        );

    }
    @Test
    @DisplayName("should not create contact when last name is null")
    public void shouldThrowExceptionWhenLastNameIsNull(){

        Assertions.assertThrows(RuntimeException.class,()->{
            cm.addContact("John",null,"0123456789");
        });
    }
    @Test
    @DisplayName("should not create contact when fisrt name is null")
    public void throwErrorWhenLastNameIsNull(){
        assertThrows(RuntimeException.class,()->{
            cm.addContact(null,"doe","0123456789");
        });
    }
    @Test
    @DisplayName("should not create when phone number is null")
    public void throwErrorWhenPhoneNumberIsNull(){
        Assertions.assertThrows(RuntimeException.class,()->{
            cm.addContact("John","Doe",null);
        });
    }

    @AfterEach
    public void afterEach(){
        System.out.println("executing after each");
    }
    @AfterAll
    public static void afterAll(){
        System.out.println("executed after all ");
    }

    @RepeatedTest(value = 5)
    @Disabled
    public void CheckingRepeatedTest(){
        Assertions.assertThrows(RuntimeException.class,()->{
            cm.addContact("John","Doe",null);
        });
    }
    @ParameterizedTest
    @ValueSource(strings = {"0123456789","0123456789","0123456789"})
    public void testingParametrize(String phoneNumber){
        cm.addContact("John","Doe",phoneNumber);
        assertAll(
                ()->assertFalse(cm.getAllContacts().isEmpty()),
                ()->assertEquals(1,cm.getAllContacts().size())
        );


    }

}