<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Generate Water Bill</title>
    <style>
        body { font-family: Arial; margin: 50px; }
        .form-container { max-width: 500px; margin: auto; padding: 20px; border: 1px solid #ddd; border-radius: 10px; }
        input, select { width: 100%; padding: 10px; margin: 10px 0; border: 1px solid #ccc; border-radius: 5px; box-sizing: border-box; }
        input[type=submit] { background: #4CAF50; color: white; font-size: 16px; cursor: pointer; }
        input[type=submit]:hover { background: #45a049; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2>Generate Water Bill</h2>
        <form method="POST" action="MainServlet">
            <input type="hidden" name="operation" value="generate">
            
            Consumer Number: <input type="number" name="consumerNumber" required><br>
            Month: <select name="billMonth" required>
                <option value="">Select Month</option>
                <option>Jan</option><option>Feb</option><option>Mar</option><option>Apr</option>
                <option>May</option><option>Jun</option><option>Jul</option><option>Aug</option>
                <option>Sep</option><option>Oct</option><option>Nov</option><option>Dec</option>
            </select><br>
            Year: <input type="number" name="year" min="2000" max="2030" required><br>
            Start Reading: <input type="number" name="startReading" required><br>
            Current Reading: <input type="number" name="currentReading" required><br>
            Connection Type: 
            <select name="connectionType" required>
                <option value="">Select Type</option>
                <option>Domestic</option>
                <option>Industrial</option>
            </select><br>
            
            <input type="submit" value="Generate Bill">
        </form>
    </div>
</body>
</html>