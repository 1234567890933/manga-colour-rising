.class public Le/a/a/o$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/a/a/o;->P(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Le/a/a/o;


# direct methods
.method public constructor <init>(Le/a/a/o;)V
    .locals 0

    iput-object p1, p0, Le/a/a/o$c;->b:Le/a/a/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Le/a/a/o$c;->b:Le/a/a/o;

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Le/a/a/o$c;->b:Le/a/a/o;

    invoke-virtual {v1}, Lb/m/b/m;->k()Landroid/content/Context;

    move-result-object v1

    const-class v2, Ltech/maryandrew/mangacolorizer/MainActivity2;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, Lb/m/b/m;->w0(Landroid/content/Intent;)V

    return-void
.end method
