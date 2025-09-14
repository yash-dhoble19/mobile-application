import { Card, CardContent, CardHeader, CardTitle } from "../ui/card";
import { Button } from "../ui/button";
import { Avatar, AvatarFallback, AvatarImage } from "../ui/avatar";
import { Badge } from "../ui/badge";
import { Edit3, Settings, Star, Award, Target } from "lucide-react";

export function ProfilePage() {
  const achievements = [
    { id: 1, title: "Early Adopter", description: "Joined in the first month", icon: Star },
    { id: 2, title: "Active User", description: "Used app for 30 days straight", icon: Target },
    { id: 3, title: "Community Builder", description: "Helped 10+ users", icon: Award }
  ];

  const stats = [
    { label: "Posts", value: "124" },
    { label: "Following", value: "256" },
    { label: "Followers", value: "189" }
  ];

  return (
    <div className="p-4 space-y-4">
      <Card>
        <CardContent className="pt-6">
          <div className="flex flex-col items-center text-center space-y-4">
            <Avatar className="h-20 w-20">
              <AvatarImage src="https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=80&h=80&fit=crop&crop=face" alt="Profile" />
              <AvatarFallback>JD</AvatarFallback>
            </Avatar>
            
            <div>
              <h2 className="text-xl font-medium">John Doe</h2>
              <p className="text-muted-foreground">Product Designer</p>
              <Badge variant="secondary" className="mt-2">Pro Member</Badge>
            </div>

            <div className="flex gap-6 text-center">
              {stats.map((stat) => (
                <div key={stat.label}>
                  <div className="font-medium">{stat.value}</div>
                  <div className="text-sm text-muted-foreground">{stat.label}</div>
                </div>
              ))}
            </div>

            <div className="flex gap-2 w-full">
              <Button variant="outline" className="flex-1">
                <Edit3 className="h-4 w-4 mr-2" />
                Edit Profile
              </Button>
              <Button variant="outline" size="icon">
                <Settings className="h-4 w-4" />
              </Button>
            </div>
          </div>
        </CardContent>
      </Card>

      <Card>
        <CardHeader>
          <CardTitle>Achievements</CardTitle>
        </CardHeader>
        <CardContent className="space-y-3">
          {achievements.map((achievement) => {
            const IconComponent = achievement.icon;
            return (
              <div key={achievement.id} className="flex items-center gap-3 p-3 rounded-lg bg-muted/50">
                <div className="h-10 w-10 rounded-full bg-primary/10 flex items-center justify-center">
                  <IconComponent className="h-5 w-5 text-primary" />
                </div>
                <div className="flex-1">
                  <h3 className="font-medium">{achievement.title}</h3>
                  <p className="text-sm text-muted-foreground">{achievement.description}</p>
                </div>
              </div>
            );
          })}
        </CardContent>
      </Card>
    </div>
  );
}