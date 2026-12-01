.class public final Lc/d/b/a/e/a/iq1;
.super Lc/d/b/a/e/a/fq1;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lc/d/b/a/e/a/fq1<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final d:Lc/d/b/a/e/a/kq1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/kq1<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/kq1;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/kq1<",
            "TE;>;I)V"
        }
    .end annotation

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    invoke-direct {p0, v0, p2}, Lc/d/b/a/e/a/fq1;-><init>(II)V

    iput-object p1, p0, Lc/d/b/a/e/a/iq1;->d:Lc/d/b/a/e/a/kq1;

    return-void
.end method
