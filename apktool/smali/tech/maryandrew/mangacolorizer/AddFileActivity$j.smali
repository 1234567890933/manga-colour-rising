.class public Ltech/maryandrew/mangacolorizer/AddFileActivity$j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/AddFileActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/AddFileActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/AddFileActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$j;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$j;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    const-class v1, Ltech/maryandrew/mangacolorizer/TrySampleActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v0, p0, Ltech/maryandrew/mangacolorizer/AddFileActivity$j;->b:Ltech/maryandrew/mangacolorizer/AddFileActivity;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
