package utils;

import java.util.concurrent.ThreadLocalRandom;

import com.github.javafaker.Faker;

public class FakeDataGenerator {
	
	private FakeDataGenerator() {}
	
	public static String generateName()
	{
		return new Faker().name().fullName();
	}
	
	public static String generateEmail()
	{
		return String.valueOf("puma_"+System.currentTimeMillis()+"@example.com");
	}
	
	public static String generatePassword()
	{
		return String.valueOf( "puma"+"0123456789");
	}
	
	public static String generateTitle()
	{
		return new Faker().job().title();
	}
	
	public static int generateDate()
	{
		return ThreadLocalRandom.current().nextInt(1, 32);
	}
	
	public static int generateMonth()
	{
		return ThreadLocalRandom.current().nextInt(1,13);
	}
	
	public static int generateYear()
	{
		return ThreadLocalRandom.current().nextInt(1960,2017);
	}
	
	public static String genrateFirstName()
	{
		return new Faker().name().firstName();
	}
	
	public static String generateLastName()
	{
		return new Faker().name().lastName();
	}
	public static String generateCompany()
	{
		return new Faker().company().name();
	}
	
	public static String generateAddress1()
	{
		return new Faker().address().fullAddress();
	}
	
	public static String generateAddress2()
	{
		return new Faker().address().secondaryAddress();
	}
	
	public static String generateCountry()
	{
		return new Faker().address().country();
	}
	
	public static String generatezipCode()
	{
		return new Faker().address().zipCode();
	}
	
	public static String generateState()
	{
		return new Faker().address().state();
	}
	
	public static String generateCity()
	{
		return new Faker().address().city();
	}
	
	public static String generateMobileNumber()
	{
		return new Faker().phoneNumber().phoneNumber();
	}
//	private String name;
//	private String email;
//	private String password;
//	private String title;
//	private int birthDate;
//	private int birthMonth;
//	private int birthYear;
//	private String firstName;
//	private String lastName;
//	private String company;
//	private String address1;
//	private String address2;
//	private String country;
//	private String zipcode;
//	private String state;
//	private String city;
//	private String mobileNumber;

}
