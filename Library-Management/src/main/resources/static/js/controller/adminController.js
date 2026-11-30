app.controller(
  "AdminController",
  function ($scope, $location, $timeout, ApiService) {
    var gridApi = null;

    $scope.showAddForm = false;
    $scope.newBook = {};
    $scope.message = "";

    $scope.dashboard = function () {
      $location.path("/dashboard");
    };

    function createButton(label, icon, callback) {
      var button = document.createElement("button");

      button.className = "grid-action-btn";
      button.innerHTML = icon;
      button.title = label;
      button.setAttribute("aria-label", label);

      button.addEventListener("click", callback);

      return button;
    }

    function displayGrid(data, isStudents) {
      var columnDefs;

      if (isStudents) {
        columnDefs = [
          { field: "s_Id", headerName: "Student ID" },
          { field: "s_Name", headerName: "Name" },
          { field: "s_Email", headerName: "Email" },
          { field: "s_Age", headerName: "Age" },
          { field: "s_MobileNo", headerName: "Mobile" },
        ];
      } else {
        columnDefs = [
          { field: "b_Id", headerName: "Book ID" },
          { field: "b_Name", headerName: "Book Name" },
          { field: "b_Author", headerName: "Author" },
          { field: "b_Isbn", headerName: "ISBN" },
          { field: "b_Copies", headerName: "Total Copies" },
          { field: "b_AvailableCopies", headerName: "Available Copies" },

          {
            headerName: "Actions",
            minWidth: 220,

            cellRenderer: function (params) {
              var container = document.createElement("div");

              // Select / Issue
              container.appendChild(
                createButton("Select / Issue", "✓", function () {
                  alert(
                    "Student ID is required to issue a book. Login functionality will be added later.",
                  );
                }),
              );

              // Delete
              container.appendChild(
                createButton("Delete", "🗑", function () {
                  if (confirm("Delete this book permanently?")) {
                    ApiService.deleteBook(params.data.b_Id)

                      .then(function () {
                        alert("Book deleted successfully.");
                        $scope.loadBooks();
                      })

                      .catch(function (error) {
                        alert(error.data?.message || "Unable to delete book.");
                      });
                  }
                }),
              );

              // Update
              container.appendChild(
                createButton("Update", "✎", function () {
                  var book = angular.copy(params.data);

                  var newName = prompt("Enter updated book name:", book.b_Name);

                  if (newName !== null && newName.trim() !== "") {
                    book.b_Name = newName.trim();

                    ApiService.updateBook(book)

                      .then(function () {
                        alert("Book updated successfully.");
                        $scope.loadBooks();
                      })

                      .catch(function (error) {
                        alert(error.data?.message || "Unable to update book.");
                      });
                  }
                }),
              );

              return container;
            },
          },
        ];
      }

      if (gridApi) {
        gridApi.destroy();
      }

      gridApi = agGrid.createGrid(document.querySelector("#adminGrid"), {
        columnDefs: columnDefs,
        rowData: data,

        pagination: true,
        paginationPageSize: 10,

        defaultColDef: {
          sortable: true,
          filter: true,
          resizable: true,
          flex: 1,
        },
      });
    }

    // Get All Books
    $scope.loadBooks = function () {
      ApiService.getAdminBooks()

        .then(function (response) {
          displayGrid(response.data, false);
          $scope.message = "";
        })

        .catch(function (error) {
          $scope.message = error.data?.message || "Unable to load books.";
        });
    };

    // Get All Students
    $scope.loadStudents = function () {
      ApiService.getStudents()

        .then(function (response) {
          displayGrid(response.data, true);
          $scope.message = "";
        })

        .catch(function (error) {
          $scope.message = error.data?.message || "Unable to load students.";
        });
    };

    // Add Book
    $scope.addBook = function () {
      ApiService.addBook($scope.newBook)

        .then(function () {
          alert("Book added successfully.");

          $scope.newBook = {};
          $scope.showAddForm = false;

          $scope.loadBooks();
        })

        .catch(function (error) {
          alert(error.data?.message || "Unable to add book.");
        });
    };

    $timeout(function () {
      $scope.loadBooks();
    }, 0);

    $scope.$on("$destroy", function () {
      if (gridApi) {
        gridApi.destroy();
      }
    });
  },
);
