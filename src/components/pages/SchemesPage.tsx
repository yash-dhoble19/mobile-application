import { Card, CardContent, CardHeader, CardTitle } from "../ui/card";
import { Badge } from "../ui/badge";
import { Button } from "../ui/button";
import { Calendar, IndianRupee, Users, Clock } from "lucide-react";

export function SchemesPage() {
  const schemes = [
    {
      id: 1,
      title: "PM-KISAN Samman Nidhi",
      description: "Direct income support to farmer families",
      amount: "₹6,000/year",
      deadline: "31st March 2024",
      eligibility: "Small & Marginal Farmers",
      status: "Active",
      applied: false
    },
    {
      id: 2,
      title: "Pradhan Mantri Fasal Bima Yojana",
      description: "Crop insurance scheme for farmers",
      amount: "Up to ₹2,00,000",
      deadline: "15th April 2024",
      eligibility: "All Farmers",
      status: "Active",
      applied: true
    },
    {
      id: 3,
      title: "Soil Health Card Scheme",
      description: "Free soil testing and nutrient management",
      amount: "Free Service",
      deadline: "Ongoing",
      eligibility: "All Farmers",
      status: "Active",
      applied: false
    },
    {
      id: 4,
      title: "Kisan Credit Card",
      description: "Easy credit access for agricultural needs",
      amount: "Up to ₹3,00,000",
      deadline: "Ongoing",
      eligibility: "Farmers with land records",
      status: "Active",
      applied: false
    }
  ];

  return (
    <div className="p-4 space-y-4">
      <div className="flex items-center justify-between">
        <h2 className="text-xl">Government Schemes</h2>
        <Badge variant="secondary">4 Available</Badge>
      </div>

      <div className="space-y-4">
        {schemes.map((scheme) => (
          <Card key={scheme.id} className={scheme.applied ? "border-green-200 bg-green-50/50" : ""}>
            <CardHeader className="pb-3">
              <div className="flex items-start justify-between">
                <div className="flex-1">
                  <CardTitle className="text-base">{scheme.title}</CardTitle>
                  <p className="text-sm text-muted-foreground mt-1">{scheme.description}</p>
                </div>
                <Badge variant={scheme.applied ? "default" : "secondary"}>
                  {scheme.applied ? "Applied" : scheme.status}
                </Badge>
              </div>
            </CardHeader>
            <CardContent className="space-y-3">
              <div className="grid grid-cols-2 gap-3 text-sm">
                <div className="flex items-center gap-2">
                  <IndianRupee className="h-4 w-4 text-green-600" />
                  <span>{scheme.amount}</span>
                </div>
                <div className="flex items-center gap-2">
                  <Calendar className="h-4 w-4 text-blue-600" />
                  <span>{scheme.deadline}</span>
                </div>
                <div className="flex items-center gap-2">
                  <Users className="h-4 w-4 text-purple-600" />
                  <span className="text-xs">{scheme.eligibility}</span>
                </div>
                <div className="flex items-center gap-2">
                  <Clock className="h-4 w-4 text-orange-600" />
                  <span className="text-xs">{scheme.status}</span>
                </div>
              </div>
              
              {!scheme.applied && (
                <Button size="sm" className="w-full mt-3">
                  Apply Now
                </Button>
              )}
              
              {scheme.applied && (
                <div className="flex items-center gap-2 mt-3 p-2 rounded-lg bg-green-100">
                  <div className="h-2 w-2 rounded-full bg-green-500" />
                  <span className="text-sm text-green-700">Application submitted successfully</span>
                </div>
              )}
            </CardContent>
          </Card>
        ))}
      </div>
    </div>
  );
}