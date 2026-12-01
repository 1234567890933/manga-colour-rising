.class public final synthetic Lc/d/d/m/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/g/f;


# static fields
.field public static final a:Lc/d/d/m/b;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/d/m/b;

    invoke-direct {v0}, Lc/d/d/m/b;-><init>()V

    sput-object v0, Lc/d/d/m/b;->a:Lc/d/d/m/b;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lc/d/d/g/e;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lc/d/d/m/c;

    const-class v1, Lc/d/d/m/e;

    check-cast p1, Lc/d/d/g/v;

    invoke-virtual {p1, v1}, Lc/d/d/g/v;->b(Ljava/lang/Class;)Ljava/util/Set;

    move-result-object p1

    .line 2
    sget-object v1, Lc/d/d/m/d;->b:Lc/d/d/m/d;

    if-nez v1, :cond_1

    const-class v2, Lc/d/d/m/d;

    monitor-enter v2

    :try_start_0
    sget-object v1, Lc/d/d/m/d;->b:Lc/d/d/m/d;

    if-nez v1, :cond_0

    new-instance v1, Lc/d/d/m/d;

    invoke-direct {v1}, Lc/d/d/m/d;-><init>()V

    sput-object v1, Lc/d/d/m/d;->b:Lc/d/d/m/d;

    :cond_0
    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception p1

    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 3
    :cond_1
    :goto_0
    invoke-direct {v0, p1, v1}, Lc/d/d/m/c;-><init>(Ljava/util/Set;Lc/d/d/m/d;)V

    return-object v0
.end method
