.class public Le/a/a/j$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/j;->z0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:[Ljava/util/ArrayList;

.field public final synthetic c:Le/a/a/j;


# direct methods
.method public constructor <init>(Le/a/a/j;[Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Le/a/a/j$d;->c:Le/a/a/j;

    iput-object p2, p0, Le/a/a/j$d;->b:[Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Le/a/a/j$d;->b:[Ljava/util/ArrayList;

    .line 1
    sget-object v1, Ltech/maryandrew/mangacolorizer/Utils;->g:Ljava/util/ArrayList;

    const/4 v2, 0x0

    .line 2
    aput-object v1, v0, v2

    iget-object v0, p0, Le/a/a/j$d;->c:Le/a/a/j;

    invoke-virtual {v0}, Lb/m/b/m;->g()Lb/m/b/p;

    move-result-object v0

    new-instance v1, Le/a/a/j$d$a;

    invoke-direct {v1, p0}, Le/a/a/j$d$a;-><init>(Le/a/a/j$d;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
