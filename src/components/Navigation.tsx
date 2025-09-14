import { Button } from "./ui/button";

interface NavigationProps {
  activeTab: string;
  onTabChange: (tab: string) => void;
}

export function Navigation({ activeTab, onTabChange }: NavigationProps) {
  const tabs = [
    { id: 'home', label: 'Home' },
    { id: 'news', label: 'News' },
    { id: 'schemes', label: 'Schemes' }
  ];

  return (
    <nav className="flex items-center justify-center gap-1 p-2 bg-background border-b border-border">
      {tabs.map((tab) => (
        <Button
          key={tab.id}
          variant={activeTab === tab.id ? "default" : "ghost"}
          size="sm"
          onClick={() => onTabChange(tab.id)}
          className="flex-1 max-w-[120px]"
        >
          {tab.label}
        </Button>
      ))}
    </nav>
  );
}