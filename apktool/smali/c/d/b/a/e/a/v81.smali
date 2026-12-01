.class public final Lc/d/b/a/e/a/v81;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/o81;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/o81<",
        "Lc/d/b/a/e/a/t81;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/d/b/a/e/a/dt1;

.field public final b:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/dt1;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/v81;->a:Lc/d/b/a/e/a/dt1;

    iput-object p2, p0, Lc/d/b/a/e/a/v81;->b:Landroid/content/Context;

    return-void
.end method

.method public static a(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/ResolveInfo;
    .locals 2

    new-instance v0, Landroid/content/Intent;

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    const-string v1, "android.intent.action.VIEW"

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const/high16 p1, 0x10000

    invoke-virtual {p0, v0, p1}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/ct1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc/d/b/a/e/a/ct1<",
            "Lc/d/b/a/e/a/t81;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/v81;->a:Lc/d/b/a/e/a/dt1;

    new-instance v1, Lc/d/b/a/e/a/u81;

    invoke-direct {v1, p0}, Lc/d/b/a/e/a/u81;-><init>(Lc/d/b/a/e/a/v81;)V

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/dt1;->d(Ljava/util/concurrent/Callable;)Lc/d/b/a/e/a/ct1;

    move-result-object v0

    return-object v0
.end method
