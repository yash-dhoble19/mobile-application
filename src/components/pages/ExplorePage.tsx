import { Card, CardContent, CardHeader, CardTitle } from "../ui/card";
import { Input } from "../ui/input";
import { Badge } from "../ui/badge";
import { Search, TrendingUp, MapPin } from "lucide-react";

export function ExplorePage() {
  const trendingItems = [
    { id: 1, title: "AI Technology", category: "Tech", posts: 1250 },
    { id: 2, title: "Mobile Design", category: "Design", posts: 890 },
    { id: 3, title: "Sustainable Living", category: "Lifestyle", posts: 674 },
    { id: 4, title: "Remote Work", category: "Business", posts: 532 }
  ];

  const nearbyEvents = [
    { id: 1, title: "Tech Meetup", location: "Downtown", date: "Tomorrow" },
    { id: 2, title: "Design Workshop", location: "Creative Hub", date: "This Weekend" },
    { id: 3, title: "Networking Event", location: "Business Center", date: "Next Week" }
  ];

  return (
    <div className="p-4 space-y-4">
      <div className="relative">
        <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 h-4 w-4 text-muted-foreground" />
        <Input 
          placeholder="Search for topics, people, or events..." 
          className="pl-10"
        />
      </div>

      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <TrendingUp className="h-5 w-5" />
            Trending Topics
          </CardTitle>
        </CardHeader>
        <CardContent className="space-y-3">
          {trendingItems.map((item) => (
            <div key={item.id} className="flex items-center justify-between p-3 rounded-lg bg-muted/50 hover:bg-muted transition-colors">
              <div>
                <h3 className="font-medium">{item.title}</h3>
                <p className="text-sm text-muted-foreground">{item.posts} posts</p>
              </div>
              <Badge variant="secondary">{item.category}</Badge>
            </div>
          ))}
        </CardContent>
      </Card>

      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <MapPin className="h-5 w-5" />
            Nearby Events
          </CardTitle>
        </CardHeader>
        <CardContent className="space-y-3">
          {nearbyEvents.map((event) => (
            <div key={event.id} className="flex items-start gap-3 p-3 rounded-lg bg-muted/50">
              <div className="h-2 w-2 rounded-full bg-blue-500 mt-2 flex-shrink-0" />
              <div className="flex-1">
                <h3 className="font-medium">{event.title}</h3>
                <p className="text-sm text-muted-foreground">{event.location} • {event.date}</p>
              </div>
            </div>
          ))}
        </CardContent>
      </Card>
    </div>
  );
}