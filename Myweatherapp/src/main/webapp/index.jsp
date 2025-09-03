<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Weather Report</title>
<style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background: linear-gradient(to right, #83a4d4, #b6fbff);
        margin: 0;
        padding: 0;
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
    }

    .weather-card {
        background-color: white;
        padding: 30px 40px;
        border-radius: 20px;
        box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
        text-align: center;
        max-width: 400px;
        width: 100%;
    }

    .weather-card img {
        width: 80px;
        margin-bottom: 10px;
    }

    .weather-card h2 {
        color: #333;
        margin-bottom: 20px;
    }

    .weather-info {
        font-size: 18px;
        color: #555;
        margin: 10px 0;
    }

    .highlight {
        font-size: 22px;
        font-weight: bold;
        color: #007BFF;
    }
</style>
</head>
<body>

<%

 String weather =  (String) request.getAttribute("weatherconditions");

String imageUrl="";

switch(weather)
{
case "rain" :
	imageUrl = "https://cdn-icons-png.flaticon.com/512/869/869869.png";
	break;
case "Rain":
	imageUrl = "https://cdn-icons-png.flaticon.com/512/1163/1163624.png";
    break;
case "Clouds":
	imageUrl = "https://cdn-icons-png.flaticon.com/512/414/414825.png"; 
    break;
case "Snow":
	imageUrl = "https://cdn-icons-png.flaticon.com/512/642/642102.png"; 
    break;
case "Thunderstorm":
	imageUrl = "https://cdn-icons-png.flaticon.com/512/1146/1146869.png"; 
    break;
default:
	imageUrl = "https://cdn-icons-png.flaticon.com/512/4150/4150897.png"; 
    break;
	
	
	
}


%>






<div class="weather-card">
    <img src="<%=imageUrl%>" alt="Weather Icon">
    <h2>Weather Report</h2>
    
    
    <div class="weather-info">
        City Name : <span class="highlight">${cityname}</span>
    </div>
    <div class="weather-info">
        Date: <span class="highlight">${date}</span>
    </div>
    <div class="weather-info">
        Temperature: <span class="highlight">${tempreature} °C</span>
    </div>
    <div class="weather-info">
        Humidity: <span class="highlight">${humidity}%</span>
    </div>
    <div class="weather-info">
        Condition: <span class="highlight">${weatherconditions}</span>
        
    </div>
    
</div>





</body>
</html>






