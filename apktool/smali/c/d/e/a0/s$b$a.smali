.class public Lc/d/e/a0/s$b$a;
.super Lc/d/e/a0/s$d;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/e/a0/s$b;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lc/d/e/a0/s<",
        "TK;TV;>.d<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lc/d/e/a0/s$b;)V
    .locals 0

    iget-object p1, p1, Lc/d/e/a0/s$b;->b:Lc/d/e/a0/s;

    invoke-direct {p0, p1}, Lc/d/e/a0/s$d;-><init>(Lc/d/e/a0/s;)V

    return-void
.end method


# virtual methods
.method public next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lc/d/e/a0/s$d;->a()Lc/d/e/a0/s$e;

    move-result-object v0

    return-object v0
.end method
