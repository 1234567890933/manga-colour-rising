.class public Lc/d/b/a/a/e$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/b/a/a/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/g1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/g1;

    invoke-direct {v0}, Lc/d/b/a/e/a/g1;-><init>()V

    iput-object v0, p0, Lc/d/b/a/a/e$a;->a:Lc/d/b/a/e/a/g1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/g1;->d:Ljava/util/HashSet;

    const-string v1, "B3EEABB8EE11C2BE770B684D95219ECB"

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    return-void
.end method
