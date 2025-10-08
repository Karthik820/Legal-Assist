'use client';

import { useState } from 'react';
import Link from 'next/link';

export default function AwarenessPage() {
  const [selectedCategory, setSelectedCategory] = useState('all');
  
  const categories = [
    { id: 'all', name: 'All Topics' },
    { id: 'rights', name: 'Basic Rights' },
    { id: 'property', name: 'Property Laws' },
    { id: 'family', name: 'Family Laws' },
    { id: 'labor', name: 'Labor Laws' },
    { id: 'criminal', name: 'Criminal Laws' }
  ];
  
  const articles = [
    {
      id: 1,
      title: 'Understanding Your Fundamental Rights',
      category: 'rights',
      summary: 'Learn about the fundamental rights guaranteed by the Constitution and how they protect you.',
      readTime: '5 min read',
      date: '2023-10-15'
    },
    {
      id: 2,
      title: 'Property Registration Process Explained',
      category: 'property',
      summary: 'A step-by-step guide to property registration in rural areas and common pitfalls to avoid.',
      readTime: '8 min read',
      date: '2023-09-22'
    },
    {
      id: 3,
      title: 'Women\'s Rights in Marriage and Divorce',
      category: 'family',
      summary: 'Important legal protections for women in marriage, divorce, and inheritance matters.',
      readTime: '7 min read',
      date: '2023-11-05'
    },
    {
      id: 4,
      title: 'Minimum Wage Laws for Agricultural Workers',
      category: 'labor',
      summary: 'Information about minimum wage requirements for agricultural laborers and how to report violations.',
      readTime: '6 min read',
      date: '2023-08-30'
    },
    {
      id: 5,
      title: 'What to Do If You\'re Wrongfully Accused',
      category: 'criminal',
      summary: 'Steps to take if you are wrongfully accused of a crime and how to protect your rights.',
      readTime: '10 min read',
      date: '2023-10-28'
    },
    {
      id: 6,
      title: 'Land Boundary Disputes: Resolution Methods',
      category: 'property',
      summary: 'Legal approaches to resolving land boundary disputes in rural areas without lengthy court battles.',
      readTime: '9 min read',
      date: '2023-09-10'
    }
  ];

  const filteredArticles = selectedCategory === 'all' 
    ? articles 
    : articles.filter(article => article.category === selectedCategory);

  return (
    <div className="container mx-auto px-4 py-8">
      <h1 className="text-3xl font-bold mb-6 text-center">Legal Awareness</h1>
      
      <div className="bg-white shadow-md rounded-lg p-6 mb-8">
        <h2 className="text-xl font-semibold mb-4">Legal Education Resources</h2>
        <p className="mb-6 text-gray-600">
          Browse our collection of articles and resources to better understand your legal rights and responsibilities.
        </p>
        
        <div className="flex overflow-x-auto pb-2 mb-6">
          <div className="flex space-x-2">
            {categories.map((category) => (
              <button
                key={category.id}
                onClick={() => setSelectedCategory(category.id)}
                className={`px-4 py-2 rounded-full whitespace-nowrap ${
                  selectedCategory === category.id
                    ? 'bg-blue-600 text-white'
                    : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
                }`}
              >
                {category.name}
              </button>
            ))}
          </div>
        </div>
      </div>
      
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
        {filteredArticles.map((article) => (
          <div key={article.id} className="bg-white rounded-lg shadow-md overflow-hidden border border-gray-200">
            <div className="p-6">
              <div className="flex justify-between items-start mb-2">
                <span className="inline-block px-2 py-1 text-xs font-semibold bg-blue-100 text-blue-800 rounded-full">
                  {categories.find(c => c.id === article.category)?.name}
                </span>
                <span className="text-sm text-gray-500">{article.date}</span>
              </div>
              
              <h3 className="font-semibold text-lg mb-2">{article.title}</h3>
              <p className="text-gray-600 mb-4">{article.summary}</p>
              
              <div className="flex justify-between items-center">
                <span className="text-sm text-gray-500">{article.readTime}</span>
                <Link href={`/awareness/${article.id}`} className="text-blue-600 hover:text-blue-800 font-medium">
                  Read More
                </Link>
              </div>
            </div>
          </div>
        ))}
      </div>
      
      {filteredArticles.length === 0 && (
        <div className="text-center py-8">
          <p className="text-gray-500">No articles found in this category.</p>
        </div>
      )}
      
      <div className="mt-12 bg-blue-50 rounded-lg p-6">
        <h2 className="text-xl font-semibold mb-4">Legal Awareness Programs</h2>
        <p className="mb-4">
          We regularly conduct legal awareness camps in rural areas. Check our upcoming schedule:
        </p>
        
        <div className="bg-white rounded-md overflow-hidden shadow-sm">
          <table className="min-w-full divide-y divide-gray-200">
            <thead className="bg-gray-50">
              <tr>
                <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                  Date
                </th>
                <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                  Location
                </th>
                <th scope="col" className="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">
                  Topic
                </th>
              </tr>
            </thead>
            <tbody className="bg-white divide-y divide-gray-200">
              <tr>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  Dec 10, 2023
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                  Rajgarh Village, Alwar
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  Land Rights and Documentation
                </td>
              </tr>
              <tr>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  Dec 15, 2023
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                  Bahadurpur, Jaipur
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  Women's Legal Rights
                </td>
              </tr>
              <tr>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  Dec 22, 2023
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm font-medium">
                  Chandpur, Bharatpur
                </td>
                <td className="px-6 py-4 whitespace-nowrap text-sm text-gray-500">
                  Government Schemes and Legal Aid
                </td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
}