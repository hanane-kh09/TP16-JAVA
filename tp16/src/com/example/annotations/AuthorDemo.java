package com.example.annotations;

@Author(name = "Hanane", date = "2025-12-25")
public class AuthorDemo {

	public static void main(String[] args) {

		Class<AuthorDemo> clazz = AuthorDemo.class;

		Author author = clazz.getAnnotation(Author.class);

		if (author != null) {
			System.out.println("Auteur : " + author.name());
			System.out.println("Date   : " + author.date());
		} else {
			System.out.println("Aucune annotation Author trouvée.");
		}
	}
}
