.class public final Lc/d/b/a/e/a/f11;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "Lc/d/b/a/e/a/ue;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lc/d/b/a/e/a/uk0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uk0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/f11;->a:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object p1, p0, Lc/d/b/a/e/a/f11;->b:Lc/d/b/a/e/a/uk0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lc/d/b/a/e/a/ue;
    .locals 1
    .annotation runtime Ljavax/annotation/CheckForNull;
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/f11;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/f11;->a:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/ue;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
