.class public final Lc/d/b/a/e/a/i51;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S::",
        "Lc/d/b/a/e/a/n81<",
        "*>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/ct1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/ct1<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public final c:Lc/d/b/a/b/k/b;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ct1;JLc/d/b/a/b/k/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/ct1<",
            "TS;>;J",
            "Lc/d/b/a/b/k/b;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/i51;->a:Lc/d/b/a/e/a/ct1;

    iput-object p4, p0, Lc/d/b/a/e/a/i51;->c:Lc/d/b/a/b/k/b;

    invoke-interface {p4}, Lc/d/b/a/b/k/b;->c()J

    move-result-wide v0

    add-long/2addr v0, p2

    iput-wide v0, p0, Lc/d/b/a/e/a/i51;->b:J

    return-void
.end method
