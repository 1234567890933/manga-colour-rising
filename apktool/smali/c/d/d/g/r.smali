.class public final synthetic Lc/d/d/g/r;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Ljava/util/Map$Entry;

.field public final c:Lc/d/d/h/a;


# direct methods
.method public constructor <init>(Ljava/util/Map$Entry;Lc/d/d/h/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/d/g/r;->b:Ljava/util/Map$Entry;

    iput-object p2, p0, Lc/d/d/g/r;->c:Lc/d/d/h/a;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc/d/d/g/r;->b:Ljava/util/Map$Entry;

    iget-object v1, p0, Lc/d/d/g/r;->c:Lc/d/d/h/a;

    .line 1
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/d/h/b;

    invoke-interface {v0, v1}, Lc/d/d/h/b;->a(Lc/d/d/h/a;)V

    return-void
.end method
