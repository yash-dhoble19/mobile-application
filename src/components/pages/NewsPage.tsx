import { Card, CardContent, CardHeader, CardTitle } from "../ui/card";
import { Badge } from "../ui/badge";
import { Button } from "../ui/button";
import { Cloud, Sun, CloudRain, Thermometer, Droplets, Wind, MapPin, Calendar, TrendingUp } from "lucide-react";

export function NewsPage() {
  const weatherData = {
    location: "Pune, Maharashtra",
    temperature: "28°C",
    condition: "Partly Cloudy",
    humidity: "65%",
    windSpeed: "12 km/h",
    rainfall: "2mm (today)",
    forecast: [
      { day: "Today", high: "32°", low: "22°", condition: "Partly Cloudy", icon: Cloud },
      { day: "Tomorrow", high: "30°", low: "20°", condition: "Light Rain", icon: CloudRain },
      { day: "Wednesday", high: "29°", low: "21°", condition: "Sunny", icon: Sun },
      { day: "Thursday", high: "31°", low: "23°", condition: "Cloudy", icon: Cloud }
    ]
  };

  const news = [
    {
      id: 1,
      title: "New Crop Insurance Scheme Launched",
      description: "Government announces enhanced crop insurance with 90% premium subsidy",
      time: "2 hours ago",
      category: "Policy",
      urgent: true
    },
    {
      id: 2,
      title: "Monsoon Update: Good Rainfall Expected",
      description: "IMD predicts above-normal rainfall in Maharashtra this season",
      time: "5 hours ago",
      category: "Weather",
      urgent: false
    },
    {
      id: 3,
      title: "Market Prices Rise for Cotton",
      description: "Cotton prices see 15% increase due to high demand from textile mills",
      time: "1 day ago",
      category: "Market",
      urgent: false
    },
    {
      id: 4,
      title: "Organic Farming Workshop Next Week",
      description: "Free training on organic farming techniques and certification process",
      time: "2 days ago",
      category: "Training",
      urgent: false
    }
  ];

  return (
    <div className="p-4 space-y-4">
      {/* Weather Card */}
      <Card className="bg-gradient-to-br from-blue-50 to-sky-100 border-blue-200">
        <CardHeader className="pb-3">
          <CardTitle className="flex items-center gap-2">
            <MapPin className="h-5 w-5 text-blue-600" />
            Weather Today
          </CardTitle>
          <p className="text-sm text-muted-foreground">{weatherData.location}</p>
        </CardHeader>
        <CardContent className="space-y-4">
          <div className="flex items-center justify-between">
            <div>
              <div className="text-2xl font-medium">{weatherData.temperature}</div>
              <div className="text-sm text-muted-foreground">{weatherData.condition}</div>
            </div>
            <Cloud className="h-12 w-12 text-blue-500" />
          </div>
          
          <div className="grid grid-cols-3 gap-3 text-sm">
            <div className="flex items-center gap-1">
              <Droplets className="h-4 w-4 text-blue-500" />
              <span>{weatherData.humidity}</span>
            </div>
            <div className="flex items-center gap-1">
              <Wind className="h-4 w-4 text-gray-500" />
              <span>{weatherData.windSpeed}</span>
            </div>
            <div className="flex items-center gap-1">
              <CloudRain className="h-4 w-4 text-blue-600" />
              <span>{weatherData.rainfall}</span>
            </div>
          </div>

          <div className="grid grid-cols-4 gap-2 mt-4">
            {weatherData.forecast.map((day, index) => {
              const IconComponent = day.icon;
              return (
                <div key={index} className="text-center p-2 rounded-lg bg-white/50">
                  <div className="text-xs text-muted-foreground">{day.day}</div>
                  <IconComponent className="h-4 w-4 mx-auto my-1 text-blue-500" />
                  <div className="text-xs">
                    <div>{day.high}</div>
                    <div className="text-muted-foreground">{day.low}</div>
                  </div>
                </div>
              );
            })}
          </div>
        </CardContent>
      </Card>

      {/* News Section */}
      <div className="flex items-center justify-between">
        <h2 className="text-xl">Agriculture News</h2>
        <Button variant="outline" size="sm">
          <TrendingUp className="h-4 w-4 mr-2" />
          View All
        </Button>
      </div>

      <div className="space-y-3">
        {news.map((item) => (
          <Card key={item.id} className={item.urgent ? "border-orange-200 bg-orange-50/50" : ""}>
            <CardContent className="p-4">
              <div className="flex items-start justify-between mb-2">
                <Badge variant={item.urgent ? "destructive" : "secondary"} className="text-xs">
                  {item.category}
                </Badge>
                <div className="flex items-center gap-1 text-xs text-muted-foreground">
                  <Calendar className="h-3 w-3" />
                  {item.time}
                </div>
              </div>
              <h3 className="font-medium mb-1">{item.title}</h3>
              <p className="text-sm text-muted-foreground">{item.description}</p>
              {item.urgent && (
                <div className="flex items-center gap-1 mt-2 text-xs text-orange-600">
                  <div className="h-1.5 w-1.5 rounded-full bg-orange-500" />
                  Urgent Update
                </div>
              )}
            </CardContent>
          </Card>
        ))}
      </div>
    </div>
  );
}