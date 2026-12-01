.class public final Lc/d/b/a/e/a/n71;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/o71;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/n71;->a:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/n71;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/o71;",
            ">;"
        }
    .end annotation

    new-instance v0, Lc/d/b/a/e/a/o71;

    iget-object v1, p0, Lc/d/b/a/e/a/n71;->a:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/n71;->b:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Lc/d/b/a/e/a/o71;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
