'use client';

import { useState } from 'react';
import Image from 'next/image';

export default function LawyersPage() {
  const [searchTerm, setSearchTerm] = useState('');
  const [selectedSpecialty, setSelectedSpecialty] = useState('all');
  
  // Mock data for lawyers
  const lawyers = [
    {
      id: 1,
      name: 'Adv. Priya Sharma',
      specialty: 'Family Law',
      experience: '12 years',
      location: 'Delhi',
      rating: 4.8,
      languages: ['Hindi', 'English'],
      image: '/vercel.svg', // Using placeholder image
      availability: 'Available for consultation'
    },
    {
      id: 2,
      name: 'Adv. Rajesh Kumar',
      specialty: 'Property Law',
      experience: '15 years',
      location: 'Mumbai',
      rating: 4.7,
      languages: ['Hindi', 'English', 'Marathi'],
      image: '/vercel.svg', // Using placeholder image
      availability: 'Available for consultation'
    },
    {
      id: 3,
      name: 'Adv. Anita Desai',
      specialty: 'Criminal Law',
      experience: '8 years',
      location: 'Bangalore',
      rating: 4.5,
      languages: ['English', 'Kannada', 'Hindi'],
      image: '/vercel.svg', // Using placeholder image
      availability: 'Available for consultation'
    },
    {
      id: 4,
      name: 'Adv. Suresh Patel',
      specialty: 'Corporate Law',
      experience: '20 years',
      location: 'Ahmedabad',
      rating: 4.9,
      languages: ['Gujarati', 'Hindi', 'English'],
      image: '/vercel.svg', // Using placeholder image
      availability: 'Available for consultation'
    },
    {
      id: 5,
      name: 'Adv. Meena Reddy',
      specialty: 'Family Law',
      experience: '10 years',
      location: 'Hyderabad',
      rating: 4.6,
      languages: ['Telugu', 'English', 'Hindi'],
      image: '/vercel.svg', // Using placeholder image
      availability: 'Available for consultation'
    },
    {
      id: 6,
      name: 'Adv. Vikram Singh',
      specialty: 'Labor Law',
      experience: '14 years',
      location: 'Chandigarh',
      rating: 4.7,
      languages: ['Punjabi', 'Hindi', 'English'],
      image: '/vercel.svg', // Using placeholder image
      availability: 'Available for consultation'
    }
  ];

  const specialties = ['all', 'Family Law', 'Property Law', 'Criminal Law', 'Corporate Law', 'Labor Law'];

  const filteredLawyers = lawyers.filter(lawyer => {
    const matchesSearch = lawyer.name.toLowerCase().includes(searchTerm.toLowerCase()) || 
                         lawyer.location.toLowerCase().includes(searchTerm.toLowerCase());
    const matchesSpecialty = selectedSpecialty === 'all' || lawyer.specialty === selectedSpecialty;
    return matchesSearch && matchesSpecialty;
  });

  const handleBookConsultation = (lawyerId: number) => {
    alert(`Booking consultation with lawyer ID: ${lawyerId}. In a complete application, this would open a booking form.`);
  };

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-6 text-center">Find a Lawyer</h1>
      
      <div className="bg-white shadow-md rounded-lg p-6 mb-8">
        <div className="flex flex-col md:flex-row gap-4 mb-6">
          <div className="flex-1">
            <label htmlFor="search" className="block text-sm font-medium text-gray-700 mb-1">
              Search by Name or Location
            </label>
            <input
              type="text"
              id="search"
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
              placeholder="Search lawyers..."
              className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
            />
          </div>
          
          <div className="md:w-1/3">
            <label htmlFor="specialty" className="block text-sm font-medium text-gray-700 mb-1">
              Specialty
            </label>
            <select
              id="specialty"
              value={selectedSpecialty}
              onChange={(e) => setSelectedSpecialty(e.target.value)}
              className="w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-blue-500 focus:border-blue-500"
            >
              {specialties.map((specialty) => (
                <option key={specialty} value={specialty}>
                  {specialty === 'all' ? 'All Specialties' : specialty}
                </option>
              ))}
            </select>
          </div>
        </div>
      </div>
      
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {filteredLawyers.map((lawyer) => (
          <div key={lawyer.id} className="bg-white rounded-lg shadow-md overflow-hidden border border-gray-200">
            <div className="p-4">
              <div className="flex items-center mb-4">
                <div className="h-16 w-16 rounded-full overflow-hidden bg-gray-200 mr-4">
                  <Image
                    src={lawyer.image}
                    alt={lawyer.name}
                    width={64}
                    height={64}
                    className="object-cover"
                  />
                </div>
                <div>
                  <h3 className="font-semibold text-lg">{lawyer.name}</h3>
                  <p className="text-blue-600">{lawyer.specialty}</p>
                </div>
              </div>
              
              <div className="space-y-2 mb-4">
                <div className="flex items-center">
                  <svg className="h-5 w-5 text-gray-500 mr-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M17.657 16.657L13.414 20.9a1.998 1.998 0 01-2.827 0l-4.244-4.243a8 8 0 1111.314 0z" />
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 11a3 3 0 11-6 0 3 3 0 016 0z" />
                  </svg>
                  <span>{lawyer.location}</span>
                </div>
                
                <div className="flex items-center">
                  <svg className="h-5 w-5 text-gray-500 mr-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M12 8v4l3 3m6-3a9 9 0 11-18 0 9 9 0 0118 0z" />
                  </svg>
                  <span>{lawyer.experience} experience</span>
                </div>
                
                <div className="flex items-center">
                  <svg className="h-5 w-5 text-yellow-500 mr-2" fill="currentColor" viewBox="0 0 20 20">
                    <path d="M9.049 2.927c.3-.921 1.603-.921 1.902 0l1.07 3.292a1 1 0 00.95.69h3.462c.969 0 1.371 1.24.588 1.81l-2.8 2.034a1 1 0 00-.364 1.118l1.07 3.292c.3.921-.755 1.688-1.54 1.118l-2.8-2.034a1 1 0 00-1.175 0l-2.8 2.034c-.784.57-1.838-.197-1.539-1.118l1.07-3.292a1 1 0 00-.364-1.118L2.98 8.72c-.783-.57-.38-1.81.588-1.81h3.461a1 1 0 00.951-.69l1.07-3.292z" />
                  </svg>
                  <span>{lawyer.rating} / 5.0</span>
                </div>
                
                <div className="flex items-center">
                  <svg className="h-5 w-5 text-gray-500 mr-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                    <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M3 5h12M9 3v2m1.048 9.5A18.022 18.022 0 016.412 9m6.088 9h7M11 21l5-10 5 10M12.751 5C11.783 10.77 8.07 15.61 3 18.129" />
                  </svg>
                  <span>{lawyer.languages.join(', ')}</span>
                </div>
              </div>
              
              <div className="border-t pt-4">
                <p className="text-green-600 mb-3">{lawyer.availability}</p>
                <button
                  onClick={() => handleBookConsultation(lawyer.id)}
                  className="w-full bg-blue-600 text-white py-2 rounded-md hover:bg-blue-700 transition-colors"
                >
                  Book Consultation
                </button>
              </div>
            </div>
          </div>
        ))}
      </div>
      
      {filteredLawyers.length === 0 && (
        <div className="text-center py-8">
          <p className="text-gray-500">No lawyers found matching your criteria. Please try a different search.</p>
        </div>
      )}
    </div>
  );
}