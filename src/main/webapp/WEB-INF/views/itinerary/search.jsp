<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>

<head>

    <title>Search Itinerary</title>

    <style>

        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 30px;
        }

        .container {
            width: 500px;
            margin: 50px auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        }

        h2 {
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 10px;
            box-sizing: border-box;
            margin-bottom: 20px;
        }

        button,
        .button {
            padding: 9px 15px;
            border: none;
            text-decoration: none;
            cursor: pointer;
            background: #0d6efd;
            color: white;
            border-radius: 4px;
        }

        .back {
            background: #6c757d;
            margin-left: 8px;
        }

    </style>

</head>

<body>

<div class="container">

    <h2>Search Itinerary</h2>

    <form
            id="searchForm"
            method="get">

        <label>
            Itinerary ID
        </label>

        <input
                type="text"
                id="itineraryId"
                placeholder="Enter Itinerary ID"
                required />

        <button type="submit">
            Search
        </button>

        <a
                class="button back"
                href="${pageContext.request.contextPath}/itinerary/list">

            Back

        </a>

    </form>

</div>


<script>

    document.getElementById("searchForm")
            .addEventListener("submit", function(event) {

                event.preventDefault();

                const itineraryId =
                    document.getElementById("itineraryId")
                            .value
                            .trim();

                if (!itineraryId) {
                    return;
                }

                this.action =
                    "${pageContext.request.contextPath}"
                    + "/itinerary/search/"
                    + encodeURIComponent(itineraryId);

                this.submit();

            });

</script>

</body>

</html>