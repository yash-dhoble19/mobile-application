import { useState } from "react";
import { Button } from "./ui/button";
import { MessageCircle } from "lucide-react";
import { AIAssistantFullPage } from "./AIAssistantFullPage";

export function AIAssistant() {
  const [isOpen, setIsOpen] = useState(false);

  const toggleAssistant = () => {
    setIsOpen(!isOpen);
  };

  const closeAssistant = () => {
    setIsOpen(false);
  };

  return (
    <>
      <div className="fixed bottom-4 right-4 z-40">
        <Button
          size="icon"
          className="h-16 w-16 rounded-full shadow-lg bg-orange-600 hover:bg-orange-700"
          onClick={toggleAssistant}
        >
          <MessageCircle className="h-7 w-7" />
        </Button>
      </div>
      
      <AIAssistantFullPage isOpen={isOpen} onClose={closeAssistant} />
    </>
  );
}