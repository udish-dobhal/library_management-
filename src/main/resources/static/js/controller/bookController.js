app.controller(
  "BooksController",
  function ($scope, $location, $timeout, ApiService) {
    var isMyBooks = $location.path() === "/my-books";
    var gridApi = null;

    $scope.pageTitle = isMyBooks ? "My Books" : "All Books";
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

    function loadData() {
      var request = isMyBooks
        ? Promise.resolve({ data: [] })
        : ApiService.getBooks();

      request
        .then(function (response) {
          gridApi.setGridOption("rowData", response.data);
        })
        .catch(function (error) {
          $scope.message = error.data?.message || "Unable to load books.";
        });
    }

    function initializeGrid() {
      var columnDefs = [
        { field: "b_Id", headerName: "Book ID" },
        { field: "b_Name", headerName: "Book Name" },
        { field: "b_Author", headerName: "Author" },
        { field: "b_Isbn", headerName: "ISBN" },
        { field: "b_Copies", headerName: "Total Copies" },
        { field: "b_AvailableCopies", headerName: "Available Copies" },

        {
          headerName: "Actions",
          minWidth: 160,

          cellRenderer: function (params) {
            var container = document.createElement("div");

            if (!isMyBooks) {
              container.appendChild(
                createButton("Select / Issue", "✓", function () {
                  alert(
                    "Student ID is required to issue a book. Login functionality will be added later.",
                  );
                }),
              );
            }

            container.appendChild(
              createButton("Delete", "🗑", function () {
                if (confirm("Are you sure you want to delete this book?")) {
                  ApiService.deleteBook(params.data.b_Id)

                    .then(function () {
                      alert("Book deleted successfully.");
                      loadData();
                    })

                    .catch(function (error) {
                      alert(error.data?.message || "Unable to delete book.");
                    });
                }
              }),
            );

            return container;
          },
        },
      ];

      gridApi = agGrid.createGrid(document.querySelector("#booksGrid"), {
        columnDefs: columnDefs,
        rowData: [],

        pagination: true,
        paginationPageSize: 10,

        defaultColDef: {
          sortable: true,
          filter: true,
          resizable: true,
          flex: 1,
        },
      });

      loadData();
    }

    $timeout(initializeGrid, 0);

    $scope.$on("$destroy", function () {
      if (gridApi) {
        gridApi.destroy();
      }
    });
  },
);
