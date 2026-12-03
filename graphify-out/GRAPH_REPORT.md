# Graph Report - graphhopper  (2026-11-17)

## Corpus Check
- Large corpus: 875 files · ~545,072 words. Semantic extraction will be expensive (many Claude tokens). Consider running on a subfolder.

## Summary
- 11268 nodes · 44202 edges · 316 communities (162 shown, 154 thin omitted)
- Extraction: 76% EXTRACTED · 24% INFERRED · 0% AMBIGUOUS · INFERRED: 10632 edges (avg confidence: 0.85)
- Token cost: 47,000 input · 9,000 output

## Community Hubs (Navigation)
- Core Utilities & REST Resources
- Tag Parsers & Encoded Values
- Country Encoded Values
- Graph Storage & Iteration
- Routing Core & Weighting
- Tag Parsers & Encoded Values II
- Encoded Values & Snapping
- Encoding Manager
- Geometry & Distance Utilities
- Routing Tests & GraphHopper Facade
- Road Access & Surface Parsers
- GHRequest / Router API
- Location Index & Query Graph
- CH Preparation
- CH Routing Tests
- Weighting & Graph Building
- Encoded Value Types
- Tag Access & Flags
- Edge Iterator Details
- OSM Import
- Graph Building & Subnetworks
- REST Resource Tests
- Import Units
- Direction Resolver
- Encoded Value Init
- Profiles & Config
- CH Storage
- PMap & Algorithm Options
- CH Prepare Edges
- OSM Access Parsers
- Routing Encoded Values
- Builder
- Routing Encoded Values
- Storage
- Storage
- Application Resources
- Storage Index
- Storage Index
- Graphhopper.Java
- Routing Querygraph
- Routing A* Landmarks
- Routing
- Storage
- OSM Conditional
- Utilities
- Search
- Weighting Custom
- Routing
- Graphhopperconfig.Java
- Value
- Storage
- GHRequestTransformer
- Utilities Parsers
- Coll
- Routing
- Reader Dem
- Isochrone Algorithm
- LayerOrBuilder
- config-example.yml
- Routing A* Landmarks
- Utilities Parsers
- Utilities Parsers
- Commons Collections
- Routing
- Storage
- Routing Contraction Hierarchies
- Routing Querygraph
- Routing
- MultiException
- Weighting Custom
- Utilities
- Reader Dem
- Utilities
- Application Resources
- Application Resources
- Routing Encoded Values
- Reader Dem
- Routing
- Reader Dem
- Routing Contraction Hierarchies
- Storage
- Utilities Parsers
- Application Resources
- Routing Utilities
- Routing Contraction Hierarchies
- Reader OSM
- Reader OSM
- Reader OSM
- Storage
- Custom Model Parsing Quirks (bare in_<areaId>, Janino whitelist)
- Reader OSM
- Routing
- Routing
- Routing
- Tile
- Storage
- Utilities Parsers
- Routing
- Routing Contraction Hierarchies
- Routing
- Application Resources
- Weighting Custom
- Utilities
- Routing Encoded Values
- Routing
- Utilities
- Routing Querygraph
- Feature
- RealtimeFeedLoadingCache
- Coll
- Routing Utilities
- Routing Querygraph
- Utilities Details
- Routing Encoded Values
- Utilities
- Weighting Custom
- Layer
- Routing Encoded Values
- Routing Contraction Hierarchies
- Storage
- Utilities
- Utilities Parsers
- Utilities
- Coll
- Utilities
- Reader OSM
- publish-maven-central.yml
- Application Cli
- Application
- Reader OSM
- Utilities Parsers
- Routing
- Reader OSM
- Isochrone Algorithm
- Utilities
- Weighting Custom
- Utilities
- Utilities
- Routing
- Feature
- Weighting Custom
- Storage
- Storage
- Utilities
- ShallowImmutablePointList
- Routing
- Isochrone Algorithm
- Storage
- Storage
- publish-github-packages.yml
- Application Resources
- Isochrone Algorithm
- Routing
- DurationParam
- Application
- Reader Dem
- Routing A* Landmarks
- Utilities Tour
- Routing Subnetwork
- Routing Utilities
- Storage
- Storage
- Utilities
- Graphhopperprofiletest.Java
- Routing
- Routing
- Routing Contraction Hierarchies
- Utilities Parsers
- GeomType
- Routing Weighting
- Reader Dem
- Routing
- Utilities Shapes
- Reader OSM
- Routing
- Utilities
- Reader OSM
- build.yml
- Routing Utilities
- Routing Contraction Hierarchies
- remove-old-artifacts.yml
- OSM Pbf
- Coll
- Reader Dem
- Storage
- Application Resources
- Coll
- Utilities
- Routing Subnetwork
- Reader OSM
- Reader
- Routing Contraction Hierarchies
- Storage
- Routing
- docker-compose.yml
- FeatureOrBuilder
- OSM Pbf
- Routing Contraction Hierarchies
- Utilities Shapes
- Utilities
- Routing
- Storage
- PtRedirectFilter
- Coll
- Reader Dem
- Reader Dem
- Routing Encoded Values
- Weighting Custom
- Routing Subnetwork
- Storage
- Utilities
- appveyor.yml
- Reader OSM
- OSM Pbf
- Routing Subnetwork
- Utilities
- VectorTile
- Application Resources
- Reader OSM
- Routing Contraction Hierarchies
- Routing
- Storage
- Application Resources
- Reader OSM
- Coll
- Isochrone Algorithm
- Reader Dem
- Utilities
- Routing Weighting
- Utilities Details
- CORSFilter
- Coll
- Routing
- trigger-benchmarks.yml
- Coll
- Coll
- Routing Contraction Hierarchies
- Reader Dem
- Routing Utilities
- Reader Dem
- Reader Dem
- Routing Encoded Values
- Utilities
- Reader Dem
- GPXEntry
- jackson/config.yml
- Reader Dem
- Routing Subnetwork
- Routing Subnetwork
- Utilities Parsers
- Utilities
- Reader Dem
- Java Stringsimilarity
- Routing Subnetwork
- Utilities Details
- Routing
- Routing A* Landmarks
- Routing
- Storage
- Utilities
- Utilities
- Commons Lang3
- Graphhopper.Java
- Reader Dem
- Reader OSM
- Routing Subnetwork
- Utilities Details
- Utilities Details
- Utilities Details
- Utilities Details
- Utilities Details
- Utilities Details
- Coll
- Reader Dem
- Reader Dem
- Reader OSM
- Routing Contraction Hierarchies
- Routing Contraction Hierarchies
- Routing
- Weighting Custom
- Storage
- ISSUE_TEMPLATE/config.yml
- Application Resources
- Storage
- Routing Subnetwork
- Routing Subnetwork
- Storage Index
- Utilities Details
- Routing
- Application Resources
- GHPoint3DTest
- Routing Weighting
- Utilities Details
- Utilities Parsers
- Utilities Parsers
- com.graphhopper:graphhopper-core
- GHPointTest
- Command
- Application Resources
- check-swap-usage.sh
- update-translations.sh
- Routing Encoded Values
- Routing Encoded Values
- Routing Encoded Values
- Routing Encoded Values
- com.graphhopper:graphhopper-parent

## God Nodes (most connected - your core abstractions)
1. `ReaderWay` - 474 edges
2. `EdgeIteratorState` - 324 edges
3. `BaseGraph` - 305 edges
4. `DecimalEncodedValue` - 254 edges
5. `Weighting` - 244 edges
6. `Country` - 241 edges
7. `IntsRef` - 218 edges
8. `GHPoint` - 212 edges
9. `EncodingManager` - 208 edges
10. `Graph` - 201 edges

## Surprising Connections (you probably didn't know these)
- `Bug Report Issue Template` --shares_data_with--> `GraphHopper Routing Engine README`  [INFERRED]
  .github/ISSUE_TEMPLATE/issue_template.md → README.md
- `Bug Report Issue Template` --conceptually_related_to--> `CONTRIBUTING Guide`  [INFERRED]
  .github/ISSUE_TEMPLATE/issue_template.md → CONTRIBUTING.md
- `BaseGraphFactory` --references--> `GraphHopper`  [EXTRACTED]
  web-bundle/src/main/java/com/graphhopper/http/GraphHopperBundle.java → core/src/main/java/com/graphhopper/GraphHopper.java
- `EncodingManagerFactory` --references--> `GraphHopper`  [EXTRACTED]
  web-bundle/src/main/java/com/graphhopper/http/GraphHopperBundle.java → core/src/main/java/com/graphhopper/GraphHopper.java
- `HasElevation` --references--> `GraphHopper`  [EXTRACTED]
  web-bundle/src/main/java/com/graphhopper/http/GraphHopperBundle.java → core/src/main/java/com/graphhopper/GraphHopper.java

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **Landmark Feature Data Pipeline (index -> parser -> encoded values -> instruction text)** — agents_landmark_node_index, agents_landmark_parser, agents_has_landmark_encoded_value, agents_landmark_name_encoded_value, agents_near_landmark_instruction_text [EXTRACTED 0.95]
- **Routing Modes Triad: Speed, Flexible, Hybrid** — readme_contraction_hierarchies_speed_mode, readme_flexible_mode, readme_hybrid_mode [EXTRACTED 1.00]
- **Contribution Workflow (rules, formatting, license, PR template)** — contributing_pr_requirements, contributing_code_formatting_rules, contributing_license_agreement, _github_pull_request_template_pull_request_template [INFERRED 0.85]

## Communities (316 total, 154 thin omitted)

### Community 0 - "Core Utilities & REST Resources"
Cohesion: 0.02
Nodes (23): Triangulator, EdgeElevationSmoothingRamer, NO, ONLY, Constants, GraphHopper, Gpx, Trk (+15 more)

### Community 1 - "Tag Parsers & Encoded Values"
Cohesion: 0.03
Nodes (19): ReaderWay, ReaderElementTest, MaxSpeedCalculatorTest, BikeTagParserTest, BusCustomModelTest, BusModeAccessParserTest, CarModeAccessParserTest, FootModeAccessParserTest (+11 more)

### Community 2 - "Country Encoded Values"
Cohesion: 0.01
Nodes (220): Country, AFG, AGO, AIA, ALB, AND, ARE, ARG (+212 more)

### Community 3 - "Graph Storage & Iteration"
Cohesion: 0.03
Nodes (15): AverageSlope, MaxSlope, IntObjectProcedure<QueryOverlay.EdgeChanges>, EdgeCheck, BaseGraphVisualizer, GraphPanel, MouseAdapter, MouseMotionAdapter (+7 more)

### Community 4 - "Routing Core & Weighting"
Cohesion: 0.03
Nodes (29): GHIntObjectHashMap, AbstractNonCHBidirAlgo, AbstractRoutingAlgorithm, AStar, CHParameters, EdgeToEdgeRoutingAlgorithm, LMApproximator, Dijkstra (+21 more)

### Community 5 - "Tag Parsers & Encoded Values II"
Cohesion: 0.02
Nodes (68): Cycleway, LANE, NO, SEPARATE, SHARED_LANE, SHOULDER, TRACK, EdgeIntAccess (+60 more)

### Community 6 - "Encoded Values & Snapping"
Cohesion: 0.03
Nodes (30): CHRoutingAlgorithmFactory, NodeOrderingProvider, NodeOrderingProvider, NodeOrderingProvider, PrepareEncoder, DecimalEncodedValue, DecimalEncodedValueImpl, Subnetwork (+22 more)

### Community 7 - "Encoding Manager"
Cohesion: 0.03
Nodes (22): DefaultWeightingFactory, TurnRestriction, VehicleSpeed, DefaultSnapFilter, EncodingManager, TransportationMode, BIKE, BUS (+14 more)

### Community 8 - "Geometry & Distance Utilities"
Cohesion: 0.03
Nodes (30): StringUtils, EdgeElevationSmoothingMovingAverage, EdgeSampling, Curvature, DistanceCalc, DistanceCalcEarth, FetchMode, ALL (+22 more)

### Community 9 - "Routing Tests & GraphHopper Facade"
Cohesion: 0.06
Nodes (8): GraphHopperTest, GraphHopper, GHPoint, IsoLabelWithCoordinates, RouteResourceClientHCTest, TestParam, POST_MAX_UNZIPPED_0, POST_MAX_UNZIPPED_1000

### Community 10 - "Road Access & Surface Parsers"
Cohesion: 0.02
Nodes (88): BikeRoadAccess, DESIGNATED, DESTINATION, DISMOUNT, MILITARY, MISSING, NO, PRIVATE (+80 more)

### Community 11 - "GHRequest / Router API"
Cohesion: 0.04
Nodes (13): JTSTriangulator, CHSolver, FlexSolver, LMSolver, Router, Solver, RouterConfig, WeightingFactory (+5 more)

### Community 12 - "Location Index & Query Graph"
Cohesion: 0.05
Nodes (6): SimpleBooleanEncodedValue, EdgeExplorer, LocationIndexTree, QueryGraphTest, LocationIndexTreeTest, DepthFirstSearchTest

### Community 13 - "CH Preparation"
Cohesion: 0.06
Nodes (9): Shortcut, EdgeBasedNodeContractorTest, GraphWithDetour, GraphWithDetourMultipleInOutEdges, GraphWithLoop, GraphWithTwoLoops, DefaultBidirPathExtractorTest, EdgeBasedTarjanSCCTest (+1 more)

### Community 14 - "CH Routing Tests"
Cohesion: 0.04
Nodes (6): Result, CHConfig, AlternativeRouteCHTest, AlternativeRouteEdgeCHTest, CHTurnCostTest, PrepareContractionHierarchiesTest

### Community 15 - "Weighting & Graph Building"
Cohesion: 0.07
Nodes (10): Dijkstra, SpeedWeighting, PathDetailsBuilderFactory, InstructionsFromEdgesTest, PathTest, RoundaboutGraph, PriorityRoutingTest, HeadingEdgeFilterTest (+2 more)

### Community 16 - "Encoded Value Types"
Cohesion: 0.03
Nodes (18): BooleanEncodedValue, IntEncodedValue, IntEncodedValueImpl, Lit, StringEncodedValue, VirtualEdgeIteratorState, AbstractAccessParser, LandmarkParser (+10 more)

### Community 17 - "Tag Access & Flags"
Cohesion: 0.04
Nodes (16): BikeAccessParser, CarAccessParser, CarAverageSpeedParser, FootAccessParser, FootAverageSpeedParser, ModeAccessParser, WayAccess, CAN_SKIP (+8 more)

### Community 18 - "Edge Iterator Details"
Cohesion: 0.03
Nodes (13): InstructionsOutgoingEdges, AllEdgesIterator, BitUtil, DecimalDetails, TimeDetails, WeightDetails, EdgeExplorer, Edge (+5 more)

### Community 19 - "OSM Import"
Cohesion: 0.04
Nodes (15): OSMReader, RestrictionTagParser, CoordinateSupplier, NodeTagSupplier, ReaderElement, ReaderNode, ReaderRelation, OSMParsers (+7 more)

### Community 20 - "Graph Building & Subnetworks"
Cohesion: 0.07
Nodes (7): HeadingResolver, Builder, DijkstraBidirectionCHTest, HeadingResolverTest, RoutingCHGraphImplTest, PrepareRoutingSubnetworksTest, TurnCostStorageTest

### Community 21 - "REST Resource Tests"
Cohesion: 0.05
Nodes (6): IsochroneResourceTest, PtRouteResourceTest, PtRouteResourceTripBasedTest, RouteResourceTest, RouteResourceTruckTest, SPTResourceTest

### Community 22 - "Import Units"
Cohesion: 0.07
Nodes (16): BusAccess, HasLandmark, HikeRating, HorseRating, HovAccess, LandmarkName, MaxAxleLoad, MaxHeight (+8 more)

### Community 23 - "Direction Resolver"
Cohesion: 0.07
Nodes (9): AdjacentEdges, DirectionResolver, Edge, Point, DirectionResolverResult, DirectionResolverOnQueryGraphTest, ExpectedEdge, ExpectedResult (+1 more)

### Community 24 - "Encoded Value Init"
Cohesion: 0.05
Nodes (10): InitializerConfig, BooleanEncodedValueTest, DecimalEncodedValueImplTest, EnumEncodedValueTest, IntEncodedValueImplTest, StringEncodedValueTest, OSMMaxAxleLoadParserTest, OSMMaxWeightParserTest (+2 more)

### Community 25 - "Profiles & Config"
Cohesion: 0.08
Nodes (5): Profile, SRTMProvider, Query, RoutingAlgorithmWithOSMTest, ViaPoint

### Community 26 - "CH Storage"
Cohesion: 0.06
Nodes (6): CHStorage, HighWeightShortcut, CHStorageBuilder, RoutingCHEdgeIteratorImpl, RoutingCHGraphImpl, CHStorageTest

### Community 27 - "PMap & Algorithm Options"
Cohesion: 0.05
Nodes (8): AlgorithmOptions, Roundabout, VehicleAccess, RoutingAlgorithmFactorySimple, MountainBikeAccessParser, RacingBikeAccessParser, PMap, MapMatching2Test

### Community 28 - "CH Prepare Edges"
Cohesion: 0.05
Nodes (5): EdgeBasedPrepareShortcut, PrepareBaseEdge, PrepareEdge, PrepareGraphEdgeExplorerImpl, PrepareShortcut

### Community 29 - "OSM Access Parsers"
Cohesion: 0.05
Nodes (12): IntsRefEdgeIntAccess, Toll, ALL, HGV, NO, OSMFootNetworkTagParser, OSMTollParser, IntsRef (+4 more)

### Community 30 - "Routing Encoded Values"
Cohesion: 0.02
Nodes (77): State, AU_ACT, AU_NSW, AU_NT, AU_QLD, AU_SA, AU_TAS, AU_VIC (+69 more)

### Community 32 - "Routing Encoded Values"
Cohesion: 0.04
Nodes (37): EdgeElevationInterpolator, RoadClass, BRIDLEWAY, BUSWAY, CONSTRUCTION, CORRIDOR, CYCLEWAY, FOOTWAY (+29 more)

### Community 34 - "Storage"
Cohesion: 0.06
Nodes (9): HeightTile, DAType, MemRef, HEAP, MMAP, GHDirectory, HeightTileTest, SubnetworkStorageTest (+1 more)

### Community 35 - "Application Resources"
Cohesion: 0.13
Nodes (11): RoadClassLink, TestProfiles, PointOutOfBoundsException, GraphHopperApplication, GraphHopperLandmarksTest, I18nResourceTest, MVTResourceTest, NearestResourceTest (+3 more)

### Community 36 - "Storage Index"
Cohesion: 0.05
Nodes (10): SpatialKeyAlgo, IndexStructureInfo, InMemConstructionIndex, InMemEntry, InMemLeafEntry, InMemTreeEntry, LineIntIndex, PixelGridTraversal (+2 more)

### Community 37 - "Storage Index"
Cohesion: 0.04
Nodes (7): LocationIndex, TileFilter, TileFilter, Visitor, BBox, NearestResource, Response

### Community 38 - "Graphhopper.Java"
Cohesion: 0.04
Nodes (4): GraphHopper, DefaultImportRegistry, ImportRegistry, GraphHopperHealthCheck

### Community 39 - "Routing Querygraph"
Cohesion: 0.09
Nodes (7): NodeBasedCHBidirPathExtractor, QueryRoutingCHGraph, RoutingCHEdgeExplorer, RoutingCHEdgeExplorer, RoutingCHEdgeIterator, RoutingCHGraph, QueryRoutingCHGraphTest

### Community 40 - "Routing A* Landmarks"
Cohesion: 0.05
Nodes (8): LandmarkExplorer, IntObjectProcedure<SPTEntry>, IntObjectPredicate<SPTEntry>, LandmarkStorage, AbstractAdjustedWeighting, LandmarkSuggestion, LMConfig, PrepareLandmarks

### Community 41 - "Routing"
Cohesion: 0.05
Nodes (11): UrbanDensity, CITY, RESIDENTIAL, RURAL, EdgeVisitor, Path, EdgeVisitor, EdgeVisitor (+3 more)

### Community 42 - "Storage"
Cohesion: 0.09
Nodes (5): SubnetworkStorage, DataAccess, DataAccessTest, MMapDataAccessTest, RAMDataAccessTest

### Community 43 - "OSM Conditional"
Cohesion: 0.07
Nodes (15): ConditionalValueParser, ConditionState, FALSE, INVALID, TRUE, DateRange, DateRangeParser, ParsedCalendar (+7 more)

### Community 44 - "Utilities"
Cohesion: 0.06
Nodes (5): DijkstraOneToMany, IntArrayListWithCap, ArrayUtil, DijkstraOneToManyTest, ArrayUtilTest

### Community 45 - "Search"
Cohesion: 0.10
Nodes (3): KValue, KVStorage, KVStorageTest

### Community 46 - "Weighting Custom"
Cohesion: 0.12
Nodes (4): GraphHopperFacade, CustomModelParserTest, CustomModel, CustomModelTest

### Community 47 - "Routing"
Cohesion: 0.07
Nodes (6): AStarCHEntry, CHEntry, DefaultBidirPathExtractor, DijkstraBidirectionEdgeCHNoSOD, DijkstraBidirectionRef, SPTEntry

### Community 48 - "Graphhopperconfig.Java"
Cohesion: 0.06
Nodes (9): GraphHopperConfig, CHPreparationHandler, LMPreparationHandler, CHPreparationHandlerTest, LMPreparationHandlerTest, Info, InfoResource, ProfileData (+1 more)

### Community 50 - "Storage"
Cohesion: 0.06
Nodes (6): AbstractTiffElevationProvider, Builder, Directory, AbstractDirectoryTester, MMapDirectoryTest, RAMDirectoryTest

### Community 51 - "GHRequestTransformer"
Cohesion: 0.07
Nodes (18): GHRequestTransformer, BaseGraphFactory, EmptyRealtimeFeedFactory, EncodingManagerFactory, GHRequestTransformerFactory, GraphHopperBundle, AbstractBinder, AbstractBinder (+10 more)

### Community 52 - "Utilities Parsers"
Cohesion: 0.06
Nodes (18): MaxSpeed, BikeCommonPriorityParser, FootPriorityParser, MountainBikePriorityParser, OSMMaxSpeedParser, RacingBikePriorityParser, PriorityCode, AVOID (+10 more)

### Community 53 - "Coll"
Cohesion: 0.11
Nodes (4): BTreeEntry, GHLongLongBTree, ReturnValue, GHLongLongBTreeTest

### Community 54 - "Routing"
Cohesion: 0.15
Nodes (4): Builder, DirectedRoutingTest, Fixture, RepeatedFixtureProvider

### Community 55 - "Reader Dem"
Cohesion: 0.11
Nodes (6): GHIntHashSet, BridgeTunnelTowerCorrection, NodeElevationInterpolator, BridgeTunnelTowerCorrectionTest, TunnelElevationInterpolatorTest, BreadthFirstSearchTest

### Community 56 - "Isochrone Algorithm"
Cohesion: 0.09
Nodes (12): ExploreType, DISTANCE, TIME, WEIGHT, IsoLabel, ShortestPathTree, ShortestPathTreeTest, TimeBasedUTurnCost (+4 more)

### Community 57 - "LayerOrBuilder"
Cohesion: 0.05
Nodes (3): LayerOrBuilder, TileOrBuilder, ValueOrBuilder

### Community 58 - "config-example.yml"
Cohesion: 0.04
Nodes (46): bind_host, port, type, archive, archived_file_count, archived_log_filename_pattern, current_log_filename, currentLogFilename (+38 more)

### Community 60 - "Utilities Parsers"
Cohesion: 0.06
Nodes (13): ArrayEdgeIntAccess, FerrySpeed, RouteNetwork, INTERNATIONAL, LOCAL, NATIONAL, REGIONAL, FerrySpeedCalculator (+5 more)

### Community 61 - "Utilities Parsers"
Cohesion: 0.07
Nodes (16): Smoothness, BAD, EXCELLENT, GOOD, HORRIBLE, IMPASSABLE, INTERMEDIATE, VERY_BAD (+8 more)

### Community 62 - "Commons Collections"
Cohesion: 0.10
Nodes (3): IntFloatBinaryHeap, EdgeBasedWitnessPathSearcher, IntFloatBinaryHeapTest

### Community 64 - "Storage"
Cohesion: 0.09
Nodes (3): BaseGraphTest, BaseGraphWithTurnCostsTest, GraphStorageViaMMapTest

### Community 65 - "Routing Contraction Hierarchies"
Cohesion: 0.08
Nodes (7): EdgeBasedNodeContractor, Params, PrepareShortcutHandler, Stats, NodeBasedNodeContractor, Params, PrepareShortcutHandler

### Community 66 - "Routing Querygraph"
Cohesion: 0.08
Nodes (8): EdgeChangeBuilder, IntProcedure, EdgeChanges, QueryOverlay, WeightsAndTimes, QueryOverlayBuilder, IntObjectPredicate<List<Snap>>, Comparator<>

### Community 67 - "Routing"
Cohesion: 0.18
Nodes (3): Fixture, FixtureProvider, RoutingAlgorithmTest

### Community 68 - "MultiException"
Cohesion: 0.09
Nodes (6): MultiException, MultiExceptionSerializer, GHJerseyViolationExceptionMapper, IllegalArgumentExceptionMapper, MultiExceptionGPXMessageBodyWriter, MultiExceptionMapper

### Community 69 - "Weighting Custom"
Cohesion: 0.09
Nodes (8): ClassHelper, ConditionalExpressionVisitor, Replacement, NameValidator, ParseResult, NoArgEvaluator, SingleArgEvaluator, ValueExpressionVisitor

### Community 70 - "Utilities"
Cohesion: 0.09
Nodes (8): TranslationHashMap, TranslationMap, TranslationMapTest, FinishInstruction, Translation, TranslationMapFactory, I18NResource, Response

### Community 71 - "Reader Dem"
Cohesion: 0.10
Nodes (5): PMTilesExtract, DirEntry, Header, PMTilesReader, PMTilesElevationProviderTest

### Community 72 - "Utilities"
Cohesion: 0.10
Nodes (6): Instructions, Instruction, ViaInstruction, FinishInstructionTest, GpxConversions, GpxConversionsTest

### Community 73 - "Application Resources"
Cohesion: 0.11
Nodes (3): MapMatchingAndorraTest, GpxTravelTimeConsistencyTest, RoutingAdditivityTest

### Community 74 - "Application Resources"
Cohesion: 0.17
Nodes (4): GraphHopperServerConfiguration, NearestResourceWithEleTest, RouteResourceWithEleTest, GraphHopperServerTestConfiguration

### Community 75 - "Routing Encoded Values"
Cohesion: 0.09
Nodes (7): CustomModelAreasDeserializer, GHPointDeserializer, JtsEnvelopeDeserializer, JtsEnvelopeSerializer, PathDetailDeserializer, StatementDeserializer, JsonFeatureCollection

### Community 76 - "Reader Dem"
Cohesion: 0.08
Nodes (4): MultiSource3ElevationProvider, MultiSourceElevationProvider, TileBasedElevationProvider, MultiSource3ElevationProviderTest

### Community 77 - "Routing"
Cohesion: 0.09
Nodes (4): AStarEntry, AStarBidirection, AStarBidirectionCH, AStarBidirectionEdgeCHNoSOD

### Community 78 - "Reader Dem"
Cohesion: 0.10
Nodes (8): PackedHeader, PackedTileCodec, PackedTileData, PMTilesElevationProvider, TerrainEncoding, MAPBOX, TERRARIUM, PackedTileCodecTest

### Community 79 - "Routing Contraction Hierarchies"
Cohesion: 0.13
Nodes (5): EdgeBasedCHBidirPathExtractor, ShortcutUnpacker, Visitor, IntObjectProcedure<QueryOverlay.EdgeChanges>, RoutingCHEdgeIteratorState

### Community 82 - "Application Resources"
Cohesion: 0.09
Nodes (7): Any, Filter, Single, Feature, FeatureIterable, FeatureIterator, VectorTileDecoder

### Community 83 - "Routing Utilities"
Cohesion: 0.08
Nodes (7): MaxSpeedCalculator, EdgeIntAccess, RoadTypeFilterImpl, RoadTypeImpl, SpeedLimitsJson, DefaultMaxSpeedParser, Result

### Community 84 - "Routing Contraction Hierarchies"
Cohesion: 0.11
Nodes (6): Builder, CHPreparationGraph, OrigGraph, TurnCostFunction, PrepareGraphEdgeExplorer, PrepareGraphOrigEdgeExplorer

### Community 85 - "Reader OSM"
Cohesion: 0.13
Nodes (4): RestrictionMembers, Triple, ExtractMembersTest, QueryOverlayTest

### Community 87 - "Reader OSM"
Cohesion: 0.10
Nodes (5): SegmentNode, Pass1Handler, Pass2Handler, ReaderElementHandler, Stats

### Community 88 - "Storage"
Cohesion: 0.12
Nodes (3): AllEdgeIterator, EdgeIteratorStateImpl, EncodedBytes

### Community 89 - "Custom Model Parsing Quirks (bare in_<areaId>, Janino whitelist)"
Cohesion: 0.09
Nodes (31): Bug Report Issue Template, Pull Request Template, AGENTS.md Repository Guidelines, Custom Model Parsing Quirks (bare in_<areaId>, Janino whitelist), Encoded Values Registered via ImportUnits, has_landmark Boolean Encoded Value, landmark_name String Encoded Value, LandmarkNodeIndex 100m Grid Index (+23 more)

### Community 90 - "Reader OSM"
Cohesion: 0.12
Nodes (4): CHProfile, GraphHopperOSMTest, GraphHopper, Thread

### Community 91 - "Routing"
Cohesion: 0.11
Nodes (5): AbstractBidirCHAlgo, CHLevelEdgeFilter, AbstractBidirectionEdgeCHNoSOD, BidirPathExtractor, CHEdgeFilter

### Community 92 - "Routing"
Cohesion: 0.10
Nodes (7): CHPathCalculator, CurbsideAutoHelper, EdgeRestrictions, PathCalculator, DirectedEdgeFilter, Result, ViaRouting

### Community 93 - "Routing"
Cohesion: 0.13
Nodes (4): InstructionsFromEdges, RoundaboutInstructionTest, RoundaboutInstruction, InstructionListRepresentationTest

### Community 96 - "Utilities Parsers"
Cohesion: 0.09
Nodes (7): canInterpolate(), ElevationProvider, getEle(), init(), release(), LandmarkNode, LandmarkNodeIndex

### Community 99 - "Routing"
Cohesion: 0.19
Nodes (3): CHQueryWithTurnCostsTest, Fixture, FixtureProvider

### Community 100 - "Application Resources"
Cohesion: 0.09
Nodes (7): ResponsePathDeserializerHelper, TypeReference<Map<String, Object>>, Info, ResponsePathSerializer, ResponsePathRepresentationTest, MapMatchingResourceTest, MapMatchingResourceTurnCostsTest

### Community 101 - "Weighting Custom"
Cohesion: 0.15
Nodes (3): EncodedValueLookup, CustomModelParser, DeepCopier

### Community 102 - "Utilities"
Cohesion: 0.10
Nodes (6): Leg, PtLeg, Stop, Trip, WalkLeg, InstructionList

### Community 103 - "Routing Encoded Values"
Cohesion: 0.09
Nodes (11): Crossing, MARKED, NO, RAILWAY, RAILWAY_BARRIER, TRAFFIC_SIGNALS, UNCONTROLLED, UNMARKED (+3 more)

### Community 104 - "Routing"
Cohesion: 0.11
Nodes (11): AStarCalculator, BidirAStarCalculator, BidirDijkstraCalculator, CHAStarCalculator, CHCalculator, CHDijkstraCalculator, DijkstraCalculator, DijkstraOneToManyCalculator (+3 more)

### Community 110 - "Routing Utilities"
Cohesion: 0.09
Nodes (3): GraphHopperFacade, GraphHopperFacade, GraphHopper

### Community 112 - "Utilities Details"
Cohesion: 0.11
Nodes (4): AbstractPathDetailsBuilder, ConstantDetailsBuilder, Entry, PathDetail

### Community 113 - "Routing Encoded Values"
Cohesion: 0.10
Nodes (5): EncodedValue, ImportUnit, ImportUnitSorter, DefaultImportRegistry, ImportUnitSorterTest

### Community 115 - "Weighting Custom"
Cohesion: 0.14
Nodes (8): FindMinMax, StatementSerializer, Keyword, ELSE, ELSEIF, IF, Statement, StatementDeserializerTest

### Community 117 - "Routing Encoded Values"
Cohesion: 0.12
Nodes (3): GHPointSerializer, InstructionListSerializer, PathDetailSerializer

### Community 119 - "Storage"
Cohesion: 0.14
Nodes (5): GHLock, LockFactory, AbstractLockFactoryTester, NativeFSLockFactoryTest, SimpleFSLockFactoryTest

### Community 120 - "Utilities"
Cohesion: 0.13
Nodes (4): JsonFeature, Info, PtIsochroneResource, Response

### Community 122 - "Utilities"
Cohesion: 0.11
Nodes (6): Interval, Partition, PathSimplification, Partition, Partition, Partition

### Community 123 - "Coll"
Cohesion: 0.12
Nodes (6): GHIntLongHashMap, GHLongHashSet, GHLongLongHashMap, GHLongObjectHashMap, GHObjectIntHashMap, GHUtilityTest

### Community 125 - "Reader OSM"
Cohesion: 0.19
Nodes (4): EdgeResult, NodeResult, WayToEdgeConverter, WayToEdgeConverterTest

### Community 126 - "publish-maven-central.yml"
Cohesion: 0.07
Nodes (27): GPG_PASSPHRASE, MAVEN_PASSWORD, MAVEN_USERNAME, jobs, maven-central-publish, if, runs-on, steps (+19 more)

### Community 127 - "Application Cli"
Cohesion: 0.10
Nodes (3): GraphHopperManaged, ImportCommand, MatchCommand

### Community 128 - "Application"
Cohesion: 0.12
Nodes (3): TurnCostsConfig, FeedConfiguration, RealtimeConfiguration

### Community 129 - "Reader OSM"
Cohesion: 0.14
Nodes (3): OSMFileHeader, OSMXMLHelper, OSMXmlInput

### Community 131 - "Routing"
Cohesion: 0.23
Nodes (3): EdgeBasedRoutingAlgorithmTest, SpeedWeighting, FixtureProvider

### Community 132 - "Reader OSM"
Cohesion: 0.13
Nodes (4): WayToEdgesMap, Iterator<IntCursor>, Iterator, WayToEdgesMapTest

### Community 134 - "Utilities"
Cohesion: 0.12
Nodes (3): Downloader, Unzipper, UnzipperTest

### Community 135 - "Weighting Custom"
Cohesion: 0.12
Nodes (6): CustomWeightingHelper, FindMinMaxTest, MinMax, Op, ADD, DO

### Community 139 - "Feature"
Cohesion: 0.14
Nodes (3): Feature, Layer, VectorTileEncoder

### Community 140 - "Weighting Custom"
Cohesion: 0.16
Nodes (5): CustomWeighting, EdgeToDoubleMapping, MaxCalc, Parameters, TurnPenaltyMapping

### Community 145 - "Routing"
Cohesion: 0.10
Nodes (6): DetailedIllegalArgumentException, DetailedRuntimeException, GHException, MaximumNodesExceededException, PointDistanceExceededException, PointNotFoundException

### Community 146 - "Isochrone Algorithm"
Cohesion: 0.17
Nodes (3): QuadEdgeAsReadableQuadEdge, ReadableQuadEdge, TriangulationAsReadableTriangulation

### Community 149 - "publish-github-packages.yml"
Cohesion: 0.08
Nodes (23): GITHUB_TOKEN, jobs, publish, name, on, push, contents, packages (+15 more)

### Community 153 - "Routing"
Cohesion: 0.15
Nodes (6): FlexiblePathCalculator, Params, Result, RoundTripCalculator, RoundTripRouting, AvoidEdgesWeighting

### Community 154 - "DurationParam"
Cohesion: 0.11
Nodes (4): DurationParam, GHLocationParam, GHPointParam, OffsetDateTimeParam

### Community 155 - "Application"
Cohesion: 0.17
Nodes (3): FixtureProvider, MapMatchingTest, TrkTest

### Community 157 - "Routing A* Landmarks"
Cohesion: 0.13
Nodes (5): SplitArea, Area, AreaIndex, IndexedCustomArea, AreaIndex<SplitArea>

### Community 158 - "Utilities Tour"
Cohesion: 0.13
Nodes (4): MultiPointTour, SinglePointTour, TourStrategy, SinglePointTourTest

### Community 159 - "Routing Subnetwork"
Cohesion: 0.13
Nodes (4): MaterializingConsumer, TarjanArrayIntIntMap, TarjanArrayIntSet, TarjanHashIntIntMap

### Community 166 - "Routing"
Cohesion: 0.17
Nodes (3): AlternativeInfo, AlternativeRouteEdgeCH, PotentialAlternativeInfo

### Community 167 - "Routing Contraction Hierarchies"
Cohesion: 0.21
Nodes (3): NodeBasedWitnessPathSearcher, EdgeBasedWitnessPathSearcherTest, NodeBasedWitnessPathSearcherTest

### Community 168 - "Utilities Parsers"
Cohesion: 0.15
Nodes (6): Sidewalk, NO, SEPARATE, YES, OSMSidewalkParser, OSMSidewalkParserTest

### Community 169 - "GeomType"
Cohesion: 0.13
Nodes (5): GeomType, LINESTRING, POINT, POLYGON, UNKNOWN

### Community 172 - "Routing"
Cohesion: 0.18
Nodes (3): AlternativeInfo, AlternativeRouteCH, PotentialAlternativeInfo

### Community 174 - "Reader OSM"
Cohesion: 0.13
Nodes (5): Builder, EdgeHandler, RelationProcessor, WayPreprocessor, WaySegmentParser

### Community 175 - "Routing"
Cohesion: 0.17
Nodes (3): AlternativeInfo, AlternativeRoute, IntObjectPredicate<SPTEntry>

### Community 178 - "build.yml"
Cohesion: 0.10
Nodes (19): runs-on, steps, strategy, jobs, build, java-version, name, on (+11 more)

### Community 180 - "Routing Contraction Hierarchies"
Cohesion: 0.15
Nodes (3): OrigEdgeIteratorImpl, PrepareGraphOrigEdgeIterator, CHPreparationGraphTest

### Community 181 - "remove-old-artifacts.yml"
Cohesion: 0.11
Nodes (18): jobs, remove-old-artifacts, name, on, schedule, workflow_dispatch, if, name (+10 more)

### Community 186 - "Application Resources"
Cohesion: 0.26
Nodes (3): BodyAndStatus, RouteResourceProfileSelectionTest, RouteResourceTurnCostsTest

### Community 188 - "Utilities"
Cohesion: 0.18
Nodes (3): Interval, PathSimplificationTest, TestPartition

### Community 190 - "Reader OSM"
Cohesion: 0.32
Nodes (3): OSMRestrictionConverter, RestrictionTopology, Restriction

### Community 191 - "Reader"
Cohesion: 0.14
Nodes (6): Type, FILEHEADER, NODE, RELATION, WAY, Member

### Community 194 - "Routing"
Cohesion: 0.18
Nodes (12): Algo, ASTAR_BIDIR, ASTAR_UNIDIR, CH_ASTAR, CH_DIJKSTRA, DIJKSTRA, LM_BIDIR, LM_UNIDIR (+4 more)

### Community 195 - "docker-compose.yml"
Cohesion: 0.12
Nodes (16): JAVA_OPTS, build, container_name, environment, healthcheck, image, ports, restart (+8 more)

### Community 202 - "Routing"
Cohesion: 0.21
Nodes (3): AccessWeighting, TurnCostProvider, TurnCostProvider

### Community 203 - "Storage"
Cohesion: 0.25
Nodes (5): Fixture, FixtureProvider, ShortcutUnpackerTest, TestVisitor, TurnWeightingVisitor

### Community 209 - "Routing Encoded Values"
Cohesion: 0.18
Nodes (5): EncodedValueSerializer, GetOffBike, Lanes, MaxWidth, EncodedValueSerializerTest

### Community 210 - "Weighting Custom"
Cohesion: 0.28
Nodes (3): Orientation, OrientationCalculator, CustomWeightingHelperTest

### Community 213 - "Utilities"
Cohesion: 0.19
Nodes (3): BreadthFirstSearch, DepthFirstSearch, XFirstSearch

### Community 214 - "appveyor.yml"
Cohesion: 0.14
Nodes (13): artifacts, path, build_script, cache, clone_depth, environment, JAVA_OPTS, MAVEN_OPTS (+5 more)

### Community 215 - "Reader OSM"
Cohesion: 0.22
Nodes (3): OSMRestrictionException, Result, RestrictionType

### Community 220 - "Application Resources"
Cohesion: 0.21
Nodes (3): ExtendedJsonResponseTest, Snap, Snap

### Community 222 - "Routing Contraction Hierarchies"
Cohesion: 0.21
Nodes (3): BridePathEntry, BridgePathFinder, PrepareCHEntry

### Community 228 - "Isochrone Algorithm"
Cohesion: 0.24
Nodes (3): QuadEdgeSubdivisionAsReadableTriangulation, ReadableTriangulation, Result

### Community 236 - "Routing"
Cohesion: 0.42
Nodes (3): AlternativeRouteTest, Fixture, FixtureProvider

### Community 237 - "trigger-benchmarks.yml"
Cohesion: 0.18
Nodes (10): jobs, trigger_measurement, name, on, name, run, environment, if (+2 more)

### Community 244 - "Reader Dem"
Cohesion: 0.28
Nodes (3): MultiSourceElevationProviderTest, CGIARProvider, GMTEDProvider

### Community 250 - "jackson/config.yml"
Cohesion: 0.22
Nodes (8): datareader.file, graph.location, index, index.max_region_search, pups, profiles, name, weighting

### Community 257 - "Utilities"
Cohesion: 0.43
Nodes (5): getBool(), getName(), init(), isStoreTwoDirections(), setBool()

### Community 258 - "Reader Dem"
Cohesion: 0.32
Nodes (3): CGIARProvider, GMTEDProvider, SonnyProvider

### Community 264 - "Routing A* Landmarks"
Cohesion: 0.29
Nodes (7): Algo, ASTAR_BIDIR, ASTAR_UNIDIR, DIJKSTRA, LM_BIDIR, LM_UNIDIR, PERFECT_ASTAR

### Community 265 - "Routing"
Cohesion: 0.48
Nodes (3): Fixture, FixtureProvider, RandomCHRoutingTest

### Community 286 - "Routing"
Cohesion: 0.33
Nodes (6): Algo, ASTAR_BI_BEELINE, ASTAR_UNI_BEELINE, CH_ASTAR, CH_DIJKSTRA, LM

### Community 287 - "Weighting Custom"
Cohesion: 0.33
Nodes (6): MyBus, DESIGNATED, DESTINATION, MISSING, NO, YES

### Community 289 - "ISSUE_TEMPLATE/config.yml"
Cohesion: 0.33
Nodes (5): blank_issues_enabled, contact_links, about, name, url

### Community 293 - "Routing Subnetwork"
Cohesion: 0.40
Nodes (5): State, BUILD_COMPONENT, FIND_COMPONENT, HANDLE_NEIGHBOR, UPDATE

### Community 294 - "Routing Subnetwork"
Cohesion: 0.40
Nodes (5): State, BUILD_COMPONENT, FIND_COMPONENT, HANDLE_NEIGHBOR, UPDATE

### Community 304 - "com.graphhopper:graphhopper-core"
Cohesion: 0.67
Nodes (4): com.graphhopper:graphhopper-core, com.graphhopper:graphhopper-web, com.graphhopper:graphhopper-web-api, com.graphhopper:graphhopper-web-bundle

## Ambiguous Edges - Review These
- `Landmark Detection Feature (why: surface nearby POI context per edge in route details and turn text)` → `A* Landmark-Based Hybrid Mode Introduced (0.9)`  [AMBIGUOUS]
  CHANGELOG.md · relation: conceptually_related_to

## Knowledge Gaps
- **498 isolated node(s):** `TIME`, `DISTANCE`, `WEIGHT`, `RELATION`, `FILEHEADER` (+493 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 1608 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **154 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `BaseGraph` connect `Routing Encoded Values` to `Core Utilities & REST Resources`, `Tag Parsers & Encoded Values`, `Utilities Parsers`, `Graph Storage & Iteration`, `Routing Core & Weighting`, `Routing`, `Encoded Values & Snapping`, `Encoding Manager`, `Geometry & Distance Utilities`, `Weighting Custom`, `Routing`, `GHRequest / Router API`, `Location Index & Query Graph`, `CH Preparation`, `CH Routing Tests`, `Weighting & Graph Building`, `Routing`, `Edge Iterator Details`, `OSM Import`, `Graph Building & Subnetworks`, `Import Units`, `Direction Resolver`, `CH Storage`, `Storage`, `Storage Index`, `Graphhopper.Java`, `Routing Querygraph`, `Routing A* Landmarks`, `Routing`, `Routing Weighting`, `Storage`, `Utilities`, `Search`, `Weighting Custom`, `Graphhopperconfig.Java`, `Storage`, `GHRequestTransformer`, `Routing`, `Reader Dem`, `Isochrone Algorithm`, `Storage`, `Routing A* Landmarks`, `Reader OSM`, `Storage`, `Routing Contraction Hierarchies`, `Routing`, `Storage`, `Storage`, `Utilities Parsers`, `Weighting Custom`, `Reader OSM`, `Reader OSM`, `Storage`, `Storage`, `Utilities Parsers`, `Routing`, `Routing`, `Utilities`, `Routing`, `Routing Utilities`, `Routing Contraction Hierarchies`, `Storage`, `Utilities`, `Utilities Parsers`, `Utilities`, `Reader OSM`?**
  _High betweenness centrality (0.059) - this node is a cross-community bridge._
- **What connects `TIME`, `DISTANCE`, `WEIGHT` to the rest of the system?**
  _498 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Core Utilities & REST Resources` be split into smaller, more focused modules?**
  _Cohesion score 0.01579290133507001 - nodes in this community are weakly interconnected._
- **Why does `Country` connect `Country Encoded Values` to `Core Utilities & REST Resources`, `Tag Parsers & Encoded Values II`, `Road Access & Surface Parsers`, `Weighting Custom`, `Tag Access & Flags`, `Edge Iterator Details`, `Import Units`, `Routing Encoded Values`, `OSM Access Parsers`, `Routing Encoded Values`?**
  _High betweenness centrality (0.058) - this node is a cross-community bridge._
- **Should `Tag Parsers & Encoded Values` be split into smaller, more focused modules?**
  _Cohesion score 0.03287870521913075 - nodes in this community are weakly interconnected._
- **Why does `EdgeIteratorState` connect `Edge Iterator Details` to `Core Utilities & REST Resources`, `Tag Parsers & Encoded Values`, `Utilities`, `Graph Storage & Iteration`, `Routing Core & Weighting`, `Utilities Parsers`, `Encoded Values & Snapping`, `Encoding Manager`, `Geometry & Distance Utilities`, `Weighting Custom`, `Utilities Details`, `Routing`, `Location Index & Query Graph`, `Weighting Custom`, `CH Preparation`, `Weighting & Graph Building`, `Encoded Value Types`, `CH Routing Tests`, `Utilities Details`, `Utilities Details`, `Utilities Details`, `Utilities Details`, `Utilities Details`, `Utilities Details`, `Direction Resolver`, `Routing`, `CH Storage`, `Graph Building & Subnetworks`, `OSM Import`, `Routing Utilities`, `Routing Encoded Values`, `Routing`, `Routing`, `Storage Index`, `Routing A* Landmarks`, `Routing`, `Routing Weighting`, `Utilities Details`, `Routing Querygraph`, `Utilities Shapes`, `Weighting Custom`, `Routing`, `Reader Dem`, `Storage`, `Routing A* Landmarks`, `Storage`, `Routing Contraction Hierarchies`, `Routing Querygraph`, `Utilities`, `Routing`, `Coll`, `Routing`, `Routing Contraction Hierarchies`, `Weighting Custom`, `Routing Subnetwork`, `Utilities`, `Storage`, `Routing Subnetwork`, `Routing`, `Routing`, `Application Resources`, `Routing Weighting`, `Utilities Details`, `Routing`, `Routing Querygraph`, `Utilities Details`, `Utilities`?**
  _High betweenness centrality (0.055) - this node is a cross-community bridge._

### Low-confidence Hints
_AMBIGUOUS edges — the extractor was unsure. Verify before acting on these._

- **What is the exact relationship between `Landmark Detection Feature (why: surface nearby POI context per edge in route details and turn text)` and `A* Landmark-Based Hybrid Mode Introduced (0.9)`?**
  _Edge tagged AMBIGUOUS (relation: conceptually_related_to) - confidence is low._