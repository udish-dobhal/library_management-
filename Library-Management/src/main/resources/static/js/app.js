var app = angular.module("libraryApp", ["ngRoute"]);

app.config(function ($routeProvider) {
  $routeProvider

    .when("/", {
      templateUrl: "register.html",
      controller: "RegisterController",
    })

    .when("/dashboard", {
      templateUrl: "dashboard.html",
      controller: "DashboardController",
    })

    .when("/books", {
      templateUrl: "books.html",
      controller: "BooksController",
    })

    .when("/my-books", {
      templateUrl: "books.html",
      controller: "BooksController",
    })

    .when("/admin", {
      templateUrl: "admin.html",
      controller: "AdminController",
    })

    .otherwise({
      redirectTo: "/",
    });
});
