.class public final synthetic Lc/d/b/a/e/a/r2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/dq1;


# instance fields
.field public final a:Lc/d/b/a/e/a/u2;

.field public final b:Lc/d/b/a/e/a/o2;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/u2;Lc/d/b/a/e/a/o2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/r2;->a:Lc/d/b/a/e/a/u2;

    iput-object p2, p0, Lc/d/b/a/e/a/r2;->b:Lc/d/b/a/e/a/o2;

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/r2;->a:Lc/d/b/a/e/a/u2;

    iget-object v1, p0, Lc/d/b/a/e/a/r2;->b:Lc/d/b/a/e/a/o2;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/u2;->e:Landroid/content/SharedPreferences;

    invoke-virtual {v1, v0}, Lc/d/b/a/e/a/o2;->d(Landroid/content/SharedPreferences;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
