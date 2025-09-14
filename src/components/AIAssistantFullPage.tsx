import { useState } from "react";
import { Button } from "./ui/button";
import { Mic, MicOff, X, Volume2, VolumeX, Camera, MessageSquare, Phone } from "lucide-react";

interface AIAssistantFullPageProps {
  isOpen: boolean;
  onClose: () => void;
}

export function AIAssistantFullPage({ isOpen, onClose }: AIAssistantFullPageProps) {
  const [isListening, setIsListening] = useState(false);
  const [isMuted, setIsMuted] = useState(false);

  const toggleListening = () => {
    setIsListening(!isListening);
  };

  const toggleMute = () => {
    setIsMuted(!isMuted);
  };

  if (!isOpen) return null;

  return (
    <div className="fixed inset-0 bg-black z-50 flex flex-col">
      {/* Status Bar Area */}
      <div className="h-6 bg-black"></div>
      
      {/* Main Content Area */}
      <div className="flex-1 flex flex-col items-center justify-center p-8">
        {/* AI Avatar/Icon */}
        <div className="mb-12">
          <div className="w-20 h-20 rounded-full bg-gradient-to-br from-orange-400 to-orange-600 flex items-center justify-center mb-4">
            <MessageSquare className="h-10 w-10 text-white" />
          </div>
        </div>

        {/* Voice Visualization */}
        <div className="flex items-center justify-center gap-3 mb-16">
          {[...Array(5)].map((_, i) => (
            <div
              key={i}
              className={`w-3 h-3 rounded-full transition-all duration-300 ${
                isListening 
                  ? `bg-white animate-pulse` 
                  : i === 2 ? 'bg-white' : 'bg-gray-600'
              }`}
              style={{
                animationDelay: isListening ? `${i * 0.1}s` : '0s',
                transform: isListening && i === 2 ? 'scale(1.2)' : 'scale(1)'
              }}
            />
          ))}
        </div>

        {/* Status Text */}
        <div className="text-center mb-16">
          <p className="text-white text-lg mb-2">
            {isListening ? "Listening..." : "Tap to speak"}
          </p>
          <p className="text-gray-400 text-sm">
            Ask me about weather, crops, or schemes
          </p>
        </div>
      </div>

      {/* Bottom Controls */}
      <div className="p-6">
        <div className="flex items-center justify-center gap-8 mb-6">
          {/* Mute Button */}
          <Button
            variant="ghost"
            size="icon"
            className="h-12 w-12 rounded-full bg-gray-800 hover:bg-gray-700 text-white"
            onClick={toggleMute}
          >
            {isMuted ? <VolumeX className="h-6 w-6" /> : <Volume2 className="h-6 w-6" />}
          </Button>

          {/* Main Mic Button */}
          <Button
            size="icon"
            className={`h-16 w-16 rounded-full transition-all duration-200 ${
              isListening 
                ? "bg-red-600 hover:bg-red-700 scale-110" 
                : "bg-white hover:bg-gray-100 text-black"
            }`}
            onClick={toggleListening}
          >
            {isListening ? <MicOff className="h-8 w-8" /> : <Mic className="h-8 w-8" />}
          </Button>

          {/* Camera Button */}
          <Button
            variant="ghost"
            size="icon"
            className="h-12 w-12 rounded-full bg-gray-800 hover:bg-gray-700 text-white"
          >
            <Camera className="h-6 w-6" />
          </Button>

          {/* Message Button */}
          <Button
            variant="ghost"
            size="icon"
            className="h-12 w-12 rounded-full bg-gray-800 hover:bg-gray-700 text-white"
          >
            <MessageSquare className="h-6 w-6" />
          </Button>

          {/* End Call Button */}
          <Button
            variant="ghost"
            size="icon"
            className="h-12 w-12 rounded-full bg-red-600 hover:bg-red-700 text-white"
            onClick={onClose}
          >
            <Phone className="h-6 w-6 rotate-[135deg]" />
          </Button>
        </div>

        {/* Navigation Dots */}
        <div className="flex justify-center gap-2">
          <div className="w-1 h-1 rounded-full bg-white"></div>
          <div className="w-6 h-1 rounded-full bg-white"></div>
          <div className="w-1 h-1 rounded-full bg-gray-600"></div>
        </div>
      </div>
    </div>
  );
}