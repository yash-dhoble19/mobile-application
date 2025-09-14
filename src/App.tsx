import { useState } from "react";
import { Header } from "./components/Header";
import { Navigation } from "./components/Navigation";
import { HomePage } from "./components/pages/HomePage";
import { SchemesPage } from "./components/pages/SchemesPage";
import { NewsPage } from "./components/pages/NewsPage";
import { AIAssistant } from "./components/AIAssistant";

export default function App() {
  const [activeTab, setActiveTab] = useState("home");

  const renderPage = () => {
    switch (activeTab) {
      case "home":
        return <HomePage />;
      case "news":
        return <NewsPage />;
      case "schemes":
        return <SchemesPage />;
      default:
        return <HomePage />;
    }
  };

  return (
    <div className="min-h-screen bg-background flex flex-col max-w-md mx-auto">
      <Header />
      <Navigation
        activeTab={activeTab}
        onTabChange={setActiveTab}
      />

      <main className="flex-1 overflow-y-auto">
        {renderPage()}
      </main>

      <AIAssistant />
    </div>
  );
}