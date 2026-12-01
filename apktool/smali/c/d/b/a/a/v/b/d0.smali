.class public final Lc/d/b/a/a/v/b/d0;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljavax/annotation/ParametersAreNonnullByDefault;
.end annotation


# static fields
.field public static a:Lc/d/b/a/e/a/f3;

.field public static final b:Ljava/lang/Object;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/a/v/b/d0;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    :goto_0
    sget-object v0, Lc/d/b/a/a/v/b/d0;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lc/d/b/a/a/v/b/d0;->a:Lc/d/b/a/e/a/f3;

    if-nez v1, :cond_2

    invoke-static {p1}, Lc/d/b/a/e/a/w2;->a(Landroid/content/Context;)V

    sget-object v1, Lc/d/b/a/e/a/w2;->k2:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v1}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x4

    if-eqz v1, :cond_1

    .line 3
    new-instance v1, Lc/d/b/a/a/v/b/p;

    new-instance v3, Lc/d/b/a/e/a/ho;

    invoke-direct {v3}, Lc/d/b/a/e/a/ho;-><init>()V

    invoke-direct {v1, p1, v3}, Lc/d/b/a/a/v/b/p;-><init>(Landroid/content/Context;Lc/d/b/a/e/a/bd;)V

    new-instance v3, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object p1

    const-string v4, "admob_volley"

    invoke-direct {v3, p1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance p1, Lc/d/b/a/e/a/f3;

    new-instance v4, Lc/d/b/a/e/a/nj;

    const/high16 v5, 0x1400000

    invoke-direct {v4, v3, v5}, Lc/d/b/a/e/a/nj;-><init>(Ljava/io/File;I)V

    invoke-direct {p1, v4, v1, v2}, Lc/d/b/a/e/a/f3;-><init>(Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/oo2;I)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/f3;->a()V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    .line 4
    :cond_1
    new-instance v1, Lc/d/b/a/e/a/zd;

    new-instance v3, Lc/d/b/a/e/a/ho;

    invoke-direct {v3}, Lc/d/b/a/e/a/ho;-><init>()V

    invoke-direct {v1, v3}, Lc/d/b/a/e/a/zd;-><init>(Lc/d/b/a/e/a/bd;)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v3, Lc/d/b/a/e/a/is;

    invoke-direct {v3, p1}, Lc/d/b/a/e/a/is;-><init>(Landroid/content/Context;)V

    new-instance p1, Lc/d/b/a/e/a/f3;

    new-instance v4, Lc/d/b/a/e/a/nj;

    const/high16 v5, 0x500000

    invoke-direct {v4, v3, v5}, Lc/d/b/a/e/a/nj;-><init>(Lc/d/b/a/e/a/xi;I)V

    invoke-direct {p1, v4, v1, v2}, Lc/d/b/a/e/a/f3;-><init>(Lc/d/b/a/e/a/kg2;Lc/d/b/a/e/a/oo2;I)V

    invoke-virtual {p1}, Lc/d/b/a/e/a/f3;->a()V

    .line 5
    :goto_1
    sput-object p1, Lc/d/b/a/a/v/b/d0;->a:Lc/d/b/a/e/a/f3;

    :cond_2
    monitor-exit v0

    return-void

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method


# virtual methods
.method public final a(ILjava/lang/String;Ljava/util/Map;[B)Lc/d/b/a/e/a/ct1;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;[B)",
            "Lc/d/b/a/e/a/ct1<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    move-object v0, p2

    new-instance v9, Lc/d/b/a/a/v/b/a0;

    invoke-direct {v9}, Lc/d/b/a/a/v/b/a0;-><init>()V

    new-instance v5, Lc/d/b/a/a/v/b/x;

    invoke-direct {v5, p2, v9}, Lc/d/b/a/a/v/b/x;-><init>(Ljava/lang/String;Lc/d/b/a/a/v/b/a0;)V

    new-instance v10, Lc/d/b/a/e/a/pm;

    const/4 v11, 0x0

    invoke-direct {v10, v11}, Lc/d/b/a/e/a/pm;-><init>(Ljava/lang/String;)V

    new-instance v12, Lc/d/b/a/a/v/b/y;

    move-object v1, v12

    move v2, p1

    move-object v3, p2

    move-object v4, v9

    move-object/from16 v6, p4

    move-object/from16 v7, p3

    move-object v8, v10

    invoke-direct/range {v1 .. v8}, Lc/d/b/a/a/v/b/y;-><init>(ILjava/lang/String;Lc/d/b/a/a/v/b/a0;Lc/d/b/a/e/a/e4;[BLjava/util/Map;Lc/d/b/a/e/a/pm;)V

    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    :try_start_0
    invoke-virtual {v12}, Lc/d/b/a/a/v/b/y;->l()Ljava/util/Map;

    move-result-object v1

    .line 1
    iget-object v2, v12, Lc/d/b/a/a/v/b/y;->p:[B

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v11, v2

    .line 2
    :goto_0
    invoke-static {}, Lc/d/b/a/e/a/pm;->d()Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    new-instance v2, Lc/d/b/a/e/a/jm;

    const-string v3, "GET"

    invoke-direct {v2, p2, v3, v1, v11}, Lc/d/b/a/e/a/jm;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V

    const-string v0, "onNetworkRequest"

    invoke-virtual {v10, v0, v2}, Lc/d/b/a/e/a/pm;->f(Ljava/lang/String;Lc/d/b/a/e/a/om;)V
    :try_end_0
    .catch Lc/d/b/a/e/a/se2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 4
    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_2
    :goto_1
    sget-object v0, Lc/d/b/a/a/v/b/d0;->a:Lc/d/b/a/e/a/f3;

    invoke-virtual {v0, v12}, Lc/d/b/a/e/a/f3;->b(Lc/d/b/a/e/a/s0;)Lc/d/b/a/e/a/s0;

    return-object v9
.end method
