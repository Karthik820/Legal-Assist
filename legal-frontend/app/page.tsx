import Image from "next/image";
import Link from "next/link";

export default function Home() {
  return (
    <div className="bg-white">
      {/* Hero Section */}
      <div className="relative bg-blue-800 text-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 py-24 md:py-32">
          <div className="md:w-2/3">
            <h1 className="text-4xl md:text-5xl font-bold mb-6">
              Legal Assistance for Rural Communities
            </h1>
            <p className="text-xl mb-8">
              Access legal guidance, generate documents, and connect with lawyers
              to understand and protect your legal rights.
            </p>
            <div className="flex flex-col sm:flex-row gap-4">
              <Link
                href="/chatbot"
                className="bg-white text-blue-800 px-6 py-3 rounded-md font-medium text-lg hover:bg-gray-100 transition-colors inline-block text-center"
              >
                Ask Legal Questions
              </Link>
              <Link
                href="/lawyers"
                className="bg-transparent border-2 border-white px-6 py-3 rounded-md font-medium text-lg hover:bg-blue-700 transition-colors inline-block text-center"
              >
                Find a Lawyer
              </Link>
            </div>
          </div>
        </div>
      </div>

      {/* Features Section */}
      <div className="py-16 bg-gray-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-12">
            <h2 className="text-3xl font-bold text-gray-900">Our Services</h2>
            <p className="mt-4 text-lg text-gray-600">
              Comprehensive legal assistance tailored for rural communities
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
            {/* AI Chatbot */}
            <div className="bg-white p-6 rounded-lg shadow-md">
              <div className="h-12 w-12 bg-blue-100 rounded-md flex items-center justify-center mb-4">
                <svg
                  xmlns="http://www.w3.org/2000/svg"
                  className="h-6 w-6 text-blue-600"
                  fill="none"
                  viewBox="0 0 24 24"
                  stroke="currentColor"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={2}
                    d="M8 10h.01M12 10h.01M16 10h.01M9 16H5a2 2 0 01-2-2V6a2 2 0 012-2h14a2 2 0 012 2v8a2 2 0 01-2 2h-5l-5 5v-5z"
                  />
                </svg>
              </div>
              <h3 className="text-xl font-semibold mb-2">AI Legal Assistant</h3>
              <p className="text-gray-600 mb-4">
                Get instant answers to your legal questions from our AI-powered
                assistant in simple language.
              </p>
              <Link
                href="/chatbot"
                className="text-blue-600 font-medium hover:text-blue-800"
              >
                Ask a question →
              </Link>
            </div>

            {/* Document Generator */}
            <div className="bg-white p-6 rounded-lg shadow-md">
              <div className="h-12 w-12 bg-blue-100 rounded-md flex items-center justify-center mb-4">
                <svg
                  xmlns="http://www.w3.org/2000/svg"
                  className="h-6 w-6 text-blue-600"
                  fill="none"
                  viewBox="0 0 24 24"
                  stroke="currentColor"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={2}
                    d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z"
                  />
                </svg>
              </div>
              <h3 className="text-xl font-semibold mb-2">Document Generator</h3>
              <p className="text-gray-600 mb-4">
                Create legal documents like applications, affidavits, and
                agreements with simple form inputs.
              </p>
              <Link
                href="/documents"
                className="text-blue-600 font-medium hover:text-blue-800"
              >
                Generate document →
              </Link>
            </div>

            {/* Lawyer Booking */}
            <div className="bg-white p-6 rounded-lg shadow-md">
              <div className="h-12 w-12 bg-blue-100 rounded-md flex items-center justify-center mb-4">
                <svg
                  xmlns="http://www.w3.org/2000/svg"
                  className="h-6 w-6 text-blue-600"
                  fill="none"
                  viewBox="0 0 24 24"
                  stroke="currentColor"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth={2}
                    d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z"
                  />
                </svg>
              </div>
              <h3 className="text-xl font-semibold mb-2">
                Lawyer Consultation
              </h3>
              <p className="text-gray-600 mb-4">
                Book appointments with experienced lawyers for personalized legal
                advice and representation.
              </p>
              <Link
                href="/lawyers"
                className="text-blue-600 font-medium hover:text-blue-800"
              >
                Find a lawyer →
              </Link>
            </div>
          </div>
        </div>
      </div>

      {/* Case Tracker Section */}
      <div className="py-16">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="lg:flex lg:items-center lg:justify-between">
            <div className="lg:w-1/2 mb-8 lg:mb-0">
              <h2 className="text-3xl font-bold text-gray-900 mb-4">
                Track Your Court Case
              </h2>
              <p className="text-lg text-gray-600 mb-6">
                Stay updated on your court case status without visiting the court.
                Enter your case number to get the latest updates.
              </p>
              <Link
                href="/case-tracker"
                className="bg-blue-600 text-white px-6 py-3 rounded-md font-medium hover:bg-blue-700 transition-colors inline-block"
              >
                Track Your Case
              </Link>
            </div>
            <div className="lg:w-1/2 bg-gray-100 p-6 rounded-lg">
              <div className="flex items-center justify-center h-64">
                <div className="text-center">
                  <svg
                    xmlns="http://www.w3.org/2000/svg"
                    className="h-16 w-16 text-blue-600 mx-auto mb-4"
                    fill="none"
                    viewBox="0 0 24 24"
                    stroke="currentColor"
                  >
                    <path
                      strokeLinecap="round"
                      strokeLinejoin="round"
                      strokeWidth={2}
                      d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"
                    />
                  </svg>
                  <h3 className="text-xl font-semibold">Case Tracking System</h3>
                  <p className="text-gray-600 mt-2">
                    Real-time updates on case status, next hearing date, and court
                    proceedings
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* Legal Awareness Section */}
      <div className="py-16 bg-gray-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-12">
            <h2 className="text-3xl font-bold text-gray-900">
              Legal Rights Awareness
            </h2>
            <p className="mt-4 text-lg text-gray-600">
              Educational resources to help you understand your legal rights
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
            {/* Sample Articles */}
            <div className="bg-white rounded-lg shadow-md overflow-hidden">
              <div className="h-48 bg-blue-200"></div>
              <div className="p-6">
                <h3 className="text-xl font-semibold mb-2">
                  Understanding Property Rights
                </h3>
                <p className="text-gray-600 mb-4">
                  Learn about property ownership, inheritance laws, and how to
                  protect your land rights.
                </p>
                <Link
                  href="/awareness/property-rights"
                  className="text-blue-600 font-medium hover:text-blue-800"
                >
                  Read more →
                </Link>
              </div>
            </div>

            <div className="bg-white rounded-lg shadow-md overflow-hidden">
              <div className="h-48 bg-green-200"></div>
              <div className="p-6">
                <h3 className="text-xl font-semibold mb-2">
                  Labor Laws & Worker Rights
                </h3>
                <p className="text-gray-600 mb-4">
                  Know your rights as a worker, minimum wage laws, and workplace
                  safety regulations.
                </p>
                <Link
                  href="/awareness/labor-laws"
                  className="text-blue-600 font-medium hover:text-blue-800"
                >
                  Read more →
                </Link>
              </div>
            </div>

            <div className="bg-white rounded-lg shadow-md overflow-hidden">
              <div className="h-48 bg-yellow-200"></div>
              <div className="p-6">
                <h3 className="text-xl font-semibold mb-2">
                  Family Law Essentials
                </h3>
                <p className="text-gray-600 mb-4">
                  Information about marriage, divorce, child custody, and domestic
                  violence protection.
                </p>
                <Link
                  href="/awareness/family-law"
                  className="text-blue-600 font-medium hover:text-blue-800"
                >
                  Read more →
                </Link>
              </div>
            </div>
          </div>

          <div className="text-center mt-12">
            <Link
              href="/awareness"
              className="bg-blue-600 text-white px-6 py-3 rounded-md font-medium hover:bg-blue-700 transition-colors inline-block"
            >
              Explore All Resources
            </Link>
          </div>
        </div>
      </div>
    </div>
  );
}
